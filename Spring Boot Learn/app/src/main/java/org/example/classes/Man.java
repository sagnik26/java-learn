package org.example.classes;

public class Man implements Person {
    private String name;
    private Number age;
    private String city;
    private String country;

    public Man(String name, Number age, String city, String country) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.country = country;
    }

    @Override
    public void introduce(String name) {
        System.out.println("My name is " + name);
    }

    @Override
    public void sayAge(Number age) {
        System.out.println("I am " + age + " years old!");
    }

    @Override
    public void sayWhereFrom(String city, String country) {
        System.out.println("I'm from " + city + ", " + country);
    }

    public String getName() {
        return this.name;
    }
}
