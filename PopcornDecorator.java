/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class PopcornDecorator extends TicketDecorator{
    
    public PopcornDecorator(Ticket ticket) {
        super(ticket);
    }

    @Override
    public String getDescription() {
        return ticket.getDescription() + " + Popcorn";
    }

    @Override
    public double getPrice() {
        return ticket.getPrice() + 15.0;
    }
    
}
