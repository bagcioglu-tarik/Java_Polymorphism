package org.example.company;

import java.util.Locale;
import java.util.Objects;

public class Car {
    private boolean engine;
    private int cylinders;
    private String name;
    private int wheels;

    public Car(int cylinders, String name) {
        this.cylinders = cylinders;
        this.name = name;
        this.wheels = 4;
        this.engine = true;
    }

    public String getName() {
        return name;
    }

    public int getCylinders() {
        return cylinders;
    }

    @Override
    public String toString() {
        return "Car{" +
                "engine=" + engine +
                ", cylinders=" + cylinders +
                ", name='" + name + '\'' +
                ", wheels=" + wheels +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Car car)) return false;
        return cylinders == car.cylinders && Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cylinders, name);
    }

    public String startEngine() {
        System.out.println(getClass().getSimpleName());
        return "the " + getClass().getSimpleName().toLowerCase() + "'s engine is starting";
    }
    public String accelerate() {
        System.out.println(getClass().getSimpleName());
        return "the " + getClass().getSimpleName().toLowerCase() + " is accelerating";
    }
    public String brake() {
        System.out.println(getClass().getSimpleName());
        return "the " + getClass().getSimpleName().toLowerCase(Locale.ROOT) + " is braking"; // "the car is braking" döner
    }
}
