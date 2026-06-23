/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.view;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {
    public AdminFrame() {
        setTitle("Администратор – ИС Ателье");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(44, 62, 80));
        menuPanel.setPreferredSize(new Dimension(220, 600));

        String[] menuItems = {"Заказы", "Клиенты", "Модели", "Материалы", "Продажи", "Аренда", "Пользователи", "Отчёты", "Резервное копирование"};
        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(200, 40));
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            if (item.equals("Пользователи")) {
                btn.addActionListener(e -> new UserManagementDialog(this).setVisible(true));
            }
            menuPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            menuPanel.add(btn);
        }

        JButton btnExit = new JButton("Выйти");
        btnExit.setBackground(new Color(231, 76, 60));   // красный фон
        btnExit.setForeground(Color.WHITE);              // белый текст (для контраста)
        btnExit.setFont(new Font("Arial", Font.BOLD, 14));
        btnExit.setFocusPainted(false);
        btnExit.setContentAreaFilled(false);   // отключаем стандартную заливку Look&Feel
        btnExit.setOpaque(true);               // делаем кнопку непрозрачной, чтобы фон отобразился
        btnExit.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnExit);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        JLabel welcome = new JLabel("Добро пожаловать, администратор!", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        contentPanel.add(welcome, BorderLayout.CENTER);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(menuPanel, BorderLayout.WEST);
        getContentPane().add(contentPanel, BorderLayout.CENTER);
    }
}
