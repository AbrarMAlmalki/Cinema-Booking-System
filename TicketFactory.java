/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class TicketFactory {
    public static Ticket createTicket(String type) {
        if (type == null) return null;
        switch(type.toLowerCase()) {
            case "regular": return new RegularTicket();
            case "vip": return new VIPTicket();
            case "child": return new ChildTicket();
            default: throw new IllegalArgumentException("Unknown ticket type: " + type);
        }
    }
    
}
