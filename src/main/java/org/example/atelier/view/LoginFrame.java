/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package org.example.atelier.view;

import java.awt.BorderLayout;
import javax.swing.*;
import java.sql.*;
import org.example.atelier.dao.UserDAO;
import org.example.atelier.model.User;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.BorderFactory;


public class LoginFrame extends javax.swing.JFrame {

    private JLabel[] partLabels = new JLabel[4];      
    private int[] partNumbers = new int[4];           
    private int[] correctOrder = {0, 1, 2, 3};
    private JLabel selectedPart = null;
    
    public LoginFrame() {
        initComponents();
        initCaptcha();
        setLocationRelativeTo(null); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        tfLogin = new javax.swing.JTextField();
        btnLogin = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        pfPassword = new javax.swing.JPasswordField();
        captchaContainer = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Авторизация");
        setResizable(false);
        setSize(new java.awt.Dimension(0, 0));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("Ателье");

        tfLogin.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        btnLogin.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLogin.setText("Войти");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setText("Логин");

        jLabel3.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel3.setText("Пароль");

        pfPassword.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        captchaContainer.setMinimumSize(new java.awt.Dimension(121, 121));

        javax.swing.GroupLayout captchaContainerLayout = new javax.swing.GroupLayout(captchaContainer);
        captchaContainer.setLayout(captchaContainerLayout);
        captchaContainerLayout.setHorizontalGroup(
            captchaContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 121, Short.MAX_VALUE)
        );
        captchaContainerLayout.setVerticalGroup(
            captchaContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 121, Short.MAX_VALUE)
        );

        jLabel4.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel4.setText("Собери картинку");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfLogin)
                            .addComponent(pfPassword, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(jLabel1)))
                        .addGap(10, 10, 10)))
                .addContainerGap(30, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(74, 74, 74))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(captchaContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(81, 81, 81))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(pfPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(11, 11, 11)
                .addComponent(captchaContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(btnLogin)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String login = tfLogin.getText().trim();
        String password = new String(pfPassword.getPassword());

        if (login.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Заполните все поля!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserDAO dao = new UserDAO();
        try {
            User user = dao.findByLogin(login);
            if (user == null) {
                showError("Вы ввели неверный логин или пароль. Пожалуйста проверьте ещё раз введенные данные");
                return;
            }

            if (user.isBlocked()) {
                showBlocked();
                return;
            }

            Timestamp lastActive = user.getLastActiveDate();
            if (lastActive != null) {
                long diff = System.currentTimeMillis() - lastActive.getTime();
                long days = diff / (1000 * 60 * 60 * 24);
                if (days > 30) {
                    dao.blockUser(login);
                    showBlocked();
                    return;
                }
            }

            if (!checkCaptcha()) {
                int attempts = user.getFailedAttempts() + 1;
                dao.setFailedAttempts(login, attempts);
                if (attempts >= 3) {
                    dao.blockUser(login);
                    showBlocked();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Капча собрана неверно. Пожалуйста, попробуйте ещё раз.",
                        "Ошибка капчи", JOptionPane.ERROR_MESSAGE);
                }
                refreshCaptcha();
                return;
            }

            if (!user.getPassword().equals(password)) {
                int attempts = user.getFailedAttempts() + 1;
                dao.setFailedAttempts(login, attempts);
                if (attempts >= 3) {
                    dao.blockUser(login);
                    showBlocked();
                } else {
                    showError("Вы ввели неверный логин или пароль. Пожалуйста проверьте ещё раз введенные данные");
                }
                return;
            }
            dao.resetFailedAttempts(login);
            dao.updateLastActiveDate(login);

            if (user.isMustChangePassword()) {
                new ChangePasswordFrame(login).setVisible(true);
                dispose();
                return;
            }

            JOptionPane.showMessageDialog(this, "Вы успешно авторизовались!", "Успех", JOptionPane.INFORMATION_MESSAGE);
            openMainWindow(user.getRole());
            dispose();

        } catch (SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка подключения к базе данных", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnLoginActionPerformed
      
    
    private void initCaptcha() {
        captchaContainer.removeAll();
        captchaContainer.setLayout(new BorderLayout());

        JPanel puzzlePanel = new JPanel(new GridLayout(2, 2, 1, 1));
        puzzlePanel.setBackground(Color.WHITE);

        ImageIcon[] originalIcons = new ImageIcon[4];
        int thumbSize = 60;   

        for (int i = 0; i < 4; i++) {
            String resourcePath = "/images/captcha/" + (i + 1) + ".png";
            java.net.URL imgURL = getClass().getResource(resourcePath);
            if (imgURL != null) {
                ImageIcon orig = new ImageIcon(imgURL);
                Image scaled = orig.getImage().getScaledInstance(thumbSize, thumbSize, Image.SCALE_SMOOTH);
                originalIcons[i] = new ImageIcon(scaled);
            } else {
                originalIcons[i] = new ImageIcon(); 
            }
        }

        java.util.List<Integer> order = new java.util.ArrayList<>();
        for (int i = 0; i < 4; i++) order.add(i);
        java.util.Collections.shuffle(order);

        for (int i = 0; i < 4; i++) {
            partNumbers[i] = order.get(i);   
            final int idx = i;
            partLabels[i] = new JLabel(originalIcons[order.get(i)]);
            partLabels[i].setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            partLabels[i].setOpaque(true);
            partLabels[i].setBackground(Color.WHITE);
            partLabels[i].setPreferredSize(new Dimension(thumbSize, thumbSize));
            partLabels[i].addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mousePressed(java.awt.event.MouseEvent e) {
                    partClicked(idx);   
                }
            });
            puzzlePanel.add(partLabels[idx]);
        }

        selectedPart = null;
        captchaContainer.add(puzzlePanel, BorderLayout.CENTER);
        captchaContainer.revalidate();
        captchaContainer.repaint();
    }
    
    private void partClicked(int index) {
        if (selectedPart == null) {
            selectedPart = partLabels[index];
            selectedPart.setBackground(Color.YELLOW);
        } else {
            int firstIndex = -1;
            for (int i = 0; i < 4; i++) {
                if (partLabels[i] == selectedPart) {
                    firstIndex = i;
                    break;
                }
            }
            if (firstIndex != -1) {
                ImageIcon tempIcon = (ImageIcon) selectedPart.getIcon();
                selectedPart.setIcon(partLabels[index].getIcon());
                partLabels[index].setIcon(tempIcon);

                int tempNum = partNumbers[firstIndex];
                partNumbers[firstIndex] = partNumbers[index];
                partNumbers[index] = tempNum;

                selectedPart.setBackground(Color.WHITE);
                selectedPart = null;
            }
        }
    }
    
    private boolean checkCaptcha() {
        for (int i = 0; i < 4; i++) {
            if (partNumbers[i] != correctOrder[i]) {
                return false;
            }
        }
        return true;
    }
    
    private void refreshCaptcha() {
        initCaptcha();
    }
    
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    private void showBlocked() {
        JOptionPane.showMessageDialog(this, "Вы заблокированы. Обратитесь к администратору", "Блокировка", JOptionPane.ERROR_MESSAGE);
    }

    private void openMainWindow(String role) {
        switch (role) {
            case "Администратор" -> new AdminFrame().setVisible(true);
            case "Швея", "Вязальщица" -> new MasterFrame(role).setVisible(true);
            case "Фотограф", "Нейро-инженер" -> new ContentMakerFrame(role).setVisible(true);
            default -> JOptionPane.showMessageDialog(this, "Неизвестная роль", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JPanel captchaContainer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPasswordField pfPassword;
    private javax.swing.JTextField tfLogin;
    // End of variables declaration//GEN-END:variables
}
