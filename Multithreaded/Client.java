package Multithreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public Runnable getRunnable() throws UnknownHostException, IOException {
        return () -> {
            try {
                int port = 8010;
                InetAddress addr = InetAddress.getByName("localhost");
                Socket socket = new Socket(addr, port);

                try(
                    socket;
                    PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()))
                ) {
                    toServer.println("Hello From Socket + " + socket.getLocalSocketAddress());
                    String line = fromServer.readLine();
                    System.out.println("Response from server " + line);
                }
                catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
        };
    }
    public static void main(String[] args) {
        Client client = new Client();
        for(int i=0; i<100; i++) {
            try {
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
