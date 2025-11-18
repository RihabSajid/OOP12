/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.airlineticketsystem;

/**
 *
 * @author user
 */
abstract class Seat 
{
    public abstract double calculateSeatPrice(int numberOfSeats) throws IllegalArgumentException;
    protected void validateSeats(int numberOfSeats)
    {
        if (numberOfSeats <= 0)
        {
            throw new IllegalArgumentException("Number of seats must be greater than 0!");
        }
    }
}
class BusinessClass extends Seat 
{
    @Override
    public double calculateSeatPrice(int numberOfSeats) throws IllegalArgumentException 
    {
        validateSeats(numberOfSeats);       
        double pricePerSeat = 50000;
        return numberOfSeats * pricePerSeat;
    }
}
class FirstClass extends Seat 
{
    @Override
    public double calculateSeatPrice(int numberOfSeats) throws IllegalArgumentException 
    {
        validateSeats(numberOfSeats);

        double pricePerSeat = 80000; 
        
        return numberOfSeats * pricePerSeat;
    }
}
class EconomyClass extends Seat 
{
    @Override
    public double calculateSeatPrice(int numberOfSeats) throws IllegalArgumentException 
    {
        validateSeats(numberOfSeats);

        double pricePerSeat = 20000; 
        
        return numberOfSeats * pricePerSeat;
    }
}
public class AirlineTicketSystem 
{
    public static void main(String[] args) 
    {
        Seat business = new BusinessClass();
        Seat first = new FirstClass();
        Seat economy = new EconomyClass();
        try 
        {
            System.out.println("Business Class Price: " + business.calculateSeatPrice(2));
            System.out.println("First Class Price: " + first.calculateSeatPrice(3));
            System.out.println("Economy Class Price: " + economy.calculateSeatPrice(5));
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
