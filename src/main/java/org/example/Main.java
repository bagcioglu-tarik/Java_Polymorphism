package org.example;

import org.example.arge.CarSkeleton;
import org.example.arge.ElectricCar;
import org.example.arge.GasPoweredCar;
import org.example.arge.HybridCar;
import org.example.company.Car;
import org.example.company.Ford;
import org.example.company.Holden;
import org.example.company.Mitsubishi;

public class Main {
    public static void main(String[] args) {

        Car car = new Car(8, "Base car");

        System.out.println(car.startEngine());
        System.out.println(car.accelerate());
        System.out.println(car.brake());
        System.out.println("------------------");

        Car mitsubishi = new Mitsubishi(6, "Outlander VRX 4WD");


        System.out.println(mitsubishi.startEngine());
        System.out.println(mitsubishi.accelerate());
        System.out.println(mitsubishi.brake());
        System.out.println("------------------");

        Car ford = new Ford(6, "Ford Falcon");

        System.out.println(ford.startEngine());
        System.out.println(ford.accelerate());
        System.out.println(ford.brake());
        System.out.println("------------------");

        Car holden = new Holden(6, "Holden Commodore");

        System.out.println(holden.startEngine());
        System.out.println(holden.accelerate());
        System.out.println(holden.brake());
        System.out.println("------------------");

        CarSkeleton skeleton = new CarSkeleton();
        CarSkeleton electricCar = new ElectricCar("Tesla", "This car has electric engine", 450, 55);
        CarSkeleton conventionalCar = new GasPoweredCar("Ford", "This car has combustion engine", 25, 3);
        CarSkeleton hybridCar = new HybridCar("Toyota", "This car has both combustion and electric engine", 26, 2, 3);

        electricCar.type();
        electricCar.startEngine();
        electricCar.drive();
        System.out.println(((ElectricCar) electricCar).getName());
        System.out.println(((ElectricCar) electricCar).getDescription());
        System.out.println(((ElectricCar) electricCar).getAvgKmPerCharge());
        System.out.println(((ElectricCar) electricCar).getBatterySize());
        System.out.println("------------------");

        conventionalCar.type();
        conventionalCar.startEngine();
        conventionalCar.drive();
        System.out.println(((GasPoweredCar) conventionalCar).getName());
        System.out.println(((GasPoweredCar) conventionalCar).getDescription());
        System.out.println(((GasPoweredCar) conventionalCar).getAvgKmPerLitre());
        System.out.println(((GasPoweredCar) conventionalCar).getCylinders());
        System.out.println("------------------");

        hybridCar.type();
        hybridCar.startEngine();
        hybridCar.drive();
        System.out.println(((HybridCar) hybridCar).getDescription());
        System.out.println(((HybridCar) hybridCar).getName());
        System.out.println(((HybridCar) hybridCar).getAvgKmPerLitre());
        System.out.println(((HybridCar) hybridCar).getBatterySize());
        System.out.println(((HybridCar) hybridCar).getCylinders());

    }
}