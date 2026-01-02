package Multithreaded;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.function.Consumer;

public class Server {

    public static String doHeavyWork() {
        try {
            // 1. Simulate database call
            Thread.sleep(5);
            
            // 2. CPU work - hash computation
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String data = "process this data";
            for (int i = 0; i < 1000; i++) {
                data = bytesToHex(md.digest(data.getBytes()));
            }
            
            // 3. Simulate file I/O
            Thread.sleep(5);
            
            return data.substring(0, 16);
        } catch (Exception e) {
            return "error";
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public Consumer<Socket> getConsumer() {
        return (socket) -> {
            try (
                    socket; 
                    PrintWriter toClient = new PrintWriter(socket.getOutputStream(), true)
                )
            {
                doHeavyWork();
                toClient.println("Hello from the server...");
            }
            catch(Exception ex) {
                ex.printStackTrace();
            }
        };
    }

    public void run() {
        int port = 8010;

        try (ServerSocket socket = new ServerSocket(port)) {
            // socket.setSoTimeout(10000);

            while (true) {
                System.out.println("Server is running on port: " + port);
                Socket acceptedConnection = socket.accept();

                Thread thread = new Thread(() -> getConsumer().accept(acceptedConnection));

                thread.start();
            }
        }
        catch(Exception ex) {
            ex.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Server server = new Server();

        try {
            server.run();
        }
        catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}
