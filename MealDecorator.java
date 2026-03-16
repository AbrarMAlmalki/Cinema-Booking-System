/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class MealDecorator extends TicketDecorator{
    public MealDecorator(Ticket ticket) {
        super(ticket);
    }

    @Override
    public String getDescription() {
        return ticket.getDescription() + " + Meal Combo";
    }

    @Override
    public double getPrice() {
        return ticket.getPrice() + 35.0;
    }
}
