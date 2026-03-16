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
public class Movie {
      private String title;
    private String schedule; // e.g., "8:00 PM"
    private List<Observer> observers = new ArrayList<>();

    public Movie(String title, String schedule) {
        this.title = title;
        this.schedule = schedule;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void updateSchedule(String newSchedule) {
        this.schedule = newSchedule;
        notifyObservers("Schedule for '" + title + "' changed to " + newSchedule);
    }

    private void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }

    @Override
    public String toString() {
        return title + " @ " + schedule;
    }
    
}
