/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;
import org.example.atelier.dao.UserDAO;
import org.example.atelier.model.User;

public class ChangePasswordFrame extends JFrame {
    private String login;
    private JPasswordField tfCurrent = new JPasswordField(15);
    private JPasswordField tfNew = new JPasswordField(15);
    private JPasswordField tfConfirm = new JPasswordField(15);
    private JButton btnChange = new JButton("Изменить пароль");

    public ChangePasswordFrame(String login) {
        this.login = login;
        setTitle("Смена пароля");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        initComponents();
        pack();
        setLocationRelativeTo(null);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                new LoginFrame().setVisible(true);
            }
        });
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 5, 8, 5);
        addFieldRow(panel, gbc, "Текущий пароль", tfCurrent, 0);
        addFieldRow(panel, gbc, "Новый пароль", tfNew, 1);
        addFieldRow(panel, gbc, "Подтверждение пароля", tfConfirm, 2);

        btnChange.setBackground(new Color(52, 152, 219));
        btnChange.setForeground(Color.BLACK);
        btnChange.setFont(new Font("Arial", Font.BOLD, 14));
        btnChange.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 0, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnChange, gbc);

        btnChange.addActionListener(e -> changePassword());
        getContentPane().setBackground(Color.WHITE);
        getContentPane().add(panel);
    }

    private void addFieldRow(JPanel panel, GridBagConstraints gbc, String label, JPasswordField field, int row) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = row;
        gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(lbl, gbc);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(200, 30));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        panel.add(field, gbc);
    }

    private void changePassword() {
        String current = new String(tfCurrent.getPassword());
        String newPass = new String(tfNew.getPassword());
        String confirm = new String(tfConfirm.getPassword());

        if (current.isEmpty() || newPass.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Все поля обязательны для заполнения!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!newPass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Новый пароль и подтверждение не совпадают!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserDAO dao = new UserDAO();
        try {
            User user = dao.findByLogin(login);
            if (user == null || !user.getPassword().equals(current)) {
                JOptionPane.showMessageDialog(this, "Неверный текущий пароль!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

        dao.changePassword(login, newPass);
        dao.clearMustChangePassword(login);
        dao.updateLastActiveDate(login);

            JOptionPane.showMessageDialog(this, "Пароль успешно изменён!", "Успех", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка обновления пароля", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}
