/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author refaa
 */
public class BookingManager {
     private static BookingManager instance;
    private List<Booking> bookings;

    private BookingManager() {
        bookings = new ArrayList<>();
    }

    public static synchronized BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public void addBooking(Booking b) {
        bookings.add(b);
        System.out.println("Booking added: " + b);
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
    
}
