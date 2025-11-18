/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oop12;

/**
 *
 * @author user
 */
abstract class Vehicle 
{
    abstract void start();
}
class Car extends Vehicle 
{
    String model;
    Car(String model) 
    {
        this.model = model;
    }
    @Override
    void start() 
    {
        System.out.println(model + " Car is starting");
    }
}
class Motorcycle extends Vehicle 
{
    String brand;
    Motorcycle(String brand)
    {
        this.brand = brand;
    }
    @Override
    void start() 
    {
        System.out.println(brand + " Motorcycle is starting");
    }
}
public class OOP12 
{
    public static void main(String[] args) 
    {
        Car car1 = new Car("Toyota");
        Motorcycle bike1 = new Motorcycle("Honda");

        car1.start();
        bike1.start();
    }
}
