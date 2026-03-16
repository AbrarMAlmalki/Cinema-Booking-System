/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class CustomerNotification implements Observer {
    private String customerName;

    public CustomerNotification(String name) {
        this.customerName = name;
    }

    @Override
    public void update(String message) {
        System.out.println("Notify " + customerName + ": " + message);
    }
    
}
