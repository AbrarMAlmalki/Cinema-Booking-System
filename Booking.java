/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class Booking {
     private String customerName;
    private Ticket ticket;
    private PaymentStrategy paymentStrategy;
    private Movie movie;

    public Booking(String customerName, Ticket ticket, PaymentStrategy paymentStrategy, Movie movie) {
        this.customerName = customerName;
        this.ticket = ticket;
        this.paymentStrategy = paymentStrategy;
        this.movie = movie;
    }

    public boolean confirm() {
        double total = ticket.getPrice();
        System.out.println("Confirming booking for " + customerName + ": " + ticket.getDescription() +
                " for movie " + movie + ". Total = " + total);
        boolean paid = paymentStrategy.pay(total);
        if (paid) {
            BookingManager.getInstance().addBooking(this);
            return true;
        } else {
            System.out.println("Payment failed for " + customerName);
            return false;
        }
    }

    @Override
    public String toString() {
        return "Booking{" +
                "customer='" + customerName + '\'' +
                ", ticket=" + ticket.getDescription() +
                ", price=" + ticket.getPrice() +
                ", movie=" + movie +
                '}';
    }
    
}
