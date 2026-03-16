/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cinemaapp;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 *
 * @author refaa
 */
public class CinemaApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CinemaApp().createUI());
    }

    private void createUI() {
        JFrame frame = new JFrame("Cinema Booking System");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(0, 1));

        Movie movie = new Movie("Avengers", "6:00 PM");

        JTextField nameField = new JTextField();

        String[] ticketTypes = {"Regular", "VIP", "Child"};
        JComboBox<String> ticketBox = new JComboBox<>(ticketTypes);

        String[] extras = {"No Extra", "Popcorn", "3D Glasses", "Meal Combo"};
        JComboBox<String> extraBox = new JComboBox<>(extras);

        String[] payTypes = {"Cash", "Card", "Mobile"};
        JComboBox<String> payBox = new JComboBox<>(payTypes);

        JButton confirmBtn = new JButton("Confirm Booking");
        JTextArea output = new JTextArea();
        output.setEditable(false);

        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            movie.addObserver(new CustomerNotification(name));

            Ticket ticket;
            switch (ticketBox.getSelectedIndex()) {
                case 1: ticket = TicketFactory.createTicket("vip"); break;
                case 2: ticket = TicketFactory.createTicket("child"); break;
                default: ticket = TicketFactory.createTicket("regular");
            }

            switch (extraBox.getSelectedIndex()) {
                case 1: ticket = new PopcornDecorator(ticket); break;
                case 2: ticket = new Glasses3DDecorator(ticket); break;
                case 3: ticket = new MealDecorator(ticket); break;
            }

            PaymentStrategy payment;
            if (payBox.getSelectedIndex() == 1) {
                String card = JOptionPane.showInputDialog("Enter Card Number:");
                payment = new CardPayment(card);
            } else if (payBox.getSelectedIndex() == 2) {
                String id = JOptionPane.showInputDialog("Enter Mobile ID:");
                payment = new MobilePayment(id);
            } else {
                payment = new CashPayment();
            }

            Booking booking = new Booking(name, ticket, payment, movie);
            boolean ok = booking.confirm();

            if (ok) {
                output.append("Booking Confirmed for " + name + "\n");
                output.append(booking.toString() + "\n\n");
            } else {
                output.append("Payment failed for " + name + "\n");
            }
        });

        frame.add(new JLabel("Enter Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Select Ticket Type:"));
        frame.add(ticketBox);
        frame.add(new JLabel("Select Extra:"));
        frame.add(extraBox);
        frame.add(new JLabel("Payment Method:"));
        frame.add(payBox);
        frame.add(confirmBtn);
        frame.add(new JScrollPane(output));

        frame.setVisible(true);
    }
}

    

