/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinemaapp;

/**
 *
 * @author refaa
 */
public class MobilePayment implements PaymentStrategy {
    private String mobileId;

    public MobilePayment(String mobileId) {
        this.mobileId = mobileId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Processing mobile payment of " + amount + " using id " + mobileId);
        return true;
    }
}
