package Java;

/**
    - By default methods are abstract in interface.
    - Varibales can be only - public, static final.
    - A class can implement more than one interfaces.
**/
interface CarFunction {
    public void accelarate();
    public void brake();
}

/**
    - A class that cannot be instantiated directly. 
    - It serves as a blueprint for other classes and 
      can contain both abstract methods (no implementation) 
      and concrete methods (with implementation).
    - A class can extend only one abstract class.
**/
abstract class InnerCar {
    private String infotainment_brand;
    private String infotainment_size;

    InnerCar(String info_brand, String info_size) {
        this.infotainment_brand = info_brand;
        this.infotainment_size = info_size;
    }
    
    public void selecInfotainment() {
        infotainment_brand = "ABC";
        infotainment_size = "11.5 inch";
    }

    public String getInfoBrand() {
        return infotainment_brand;
    }

    public String getInfoSize() {
        return infotainment_size;
    }

    abstract int getSeats(int nums);
}

/**
    Public Class
    - Can create objects using new
    - Can be extended by other classes
    - Can have constructors, methods, and fields
**/
public class Car extends InnerCar implements CarFunction {
    private String brand;
    private int speed;
    private int seats;

    public Car(String brand, String info_brand, String info_size) {
        super(info_brand, info_size);
        this.brand = brand;
        this.speed = 0;
        this.seats = 5;
    }

    @Override
    public void accelarate() {
        speed += 10;
        System.out.println(brand + " car is accelarating with speed " + speed);
    }

    @Override
    public void brake() {
        speed = Math.max(0, speed-10);
        System.out.println(brand + " car is decelarating with speed " + speed);
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    int getSeats(int nums) {
        seats = nums;
        System.out.println(brand + " model with " + seats + " seats selected.");
        return seats;
    }

    public static void main(String[] args) {
        Car honda = new Car("Honda", "ABC", "10in");
        Car toyota = new Car("Toyota", "XYZ", "12.5in");
        honda.getSeats(7);
        toyota.getSeats(9);
        honda.accelarate();
        honda.brake();
        toyota.accelarate();
        toyota.brake();
    }
}
