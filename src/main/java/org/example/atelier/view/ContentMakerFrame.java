/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.view;

import java.awt.Dimension;
import javax.swing.*;

public class ContentMakerFrame extends JFrame {
    public ContentMakerFrame(String role) {
        setTitle(role + " – ИС Ателье");
        setSize(600, 400);
        setMinimumSize(new Dimension(500, 350));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JLabel label = new JLabel("Рабочее место " + role, SwingConstants.CENTER);
        label.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        add(label);
        JButton btnExit = new JButton("Выйти");
        btnExit.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        add(btnExit, "South");
    }
}