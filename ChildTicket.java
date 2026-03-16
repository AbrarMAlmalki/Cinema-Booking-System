/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class ChildTicket implements Ticket{
    private double price = 30.0;

    @Override
    public String getDescription() {
        return "Child Ticket";
    }

    @Override
    public double getPrice() {
        return price;
    }
    
}
