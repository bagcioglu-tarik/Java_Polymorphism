package org.example.arge;

public class CarSkeleton {
    private String name;
    private String description;

    public CarSkeleton() {
    }

    public CarSkeleton(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    protected void runEngine() {
        System.out.println("Engine is running");
    }

    public void startEngine() {
        System.out.println("Engine has started");
    }

    public void drive() {
        this.runEngine();
    }

    public void type() {
        System.out.println(getClass().getSimpleName());
    }
}
