/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class TicketDecorator implements Ticket{
    
     protected Ticket ticket;

    public TicketDecorator(Ticket ticket) {
        this.ticket = ticket;
    }

    @Override
    public String getDescription() {
        return ticket.getDescription();
    }

    @Override
    public double getPrice() {
        return ticket.getPrice();
    }
    
}
