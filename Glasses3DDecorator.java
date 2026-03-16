/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class Glasses3DDecorator extends TicketDecorator{
     public Glasses3DDecorator(Ticket ticket) {
        super(ticket);
    }

    @Override
    public String getDescription() {
        return ticket.getDescription() + " + 3D Glasses";
    }

    @Override
    public double getPrice() {
        return ticket.getPrice() + 10.0;
    }
    
}
