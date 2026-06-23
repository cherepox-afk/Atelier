/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.view;

import org.example.atelier.dao.UserDAO;
import org.example.atelier.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.util.List;

public class UserManagementDialog extends JDialog {
    private JTable table;
    private DefaultTableModel tableModel;

    public UserManagementDialog(JFrame parent) {
        super(parent, "Управление пользователями", true);
        setSize(700, 400);
        setMinimumSize(new Dimension(700, 200));
        setLocationRelativeTo(parent);
        initComponents();
        loadUsers();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Логин", "Роль", "Фамилия", "Имя", "Отчество", "Заблокирован"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setRowHeight(22);

        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                String text = (value instanceof Boolean && (Boolean) value) ? "Да" : "Нет";
                super.getTableCellRendererComponent(table, text, isSelected, hasFocus, row, column);
                return this;
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("Добавить");
        JButton btnEdit = new JButton("Редактировать");
        JButton btnUnblock = new JButton("Разблокировать");
        JButton btnRefresh = new JButton("Обновить");

        Font btnFont = new Font("Arial", Font.PLAIN, 14);
        btnAdd.setFont(btnFont);
        btnEdit.setFont(btnFont);
        btnUnblock.setFont(btnFont);
        btnRefresh.setFont(btnFont);

        btnAdd.addActionListener(e -> addUser());
        btnEdit.addActionListener(e -> editUser());
        btnUnblock.addActionListener(e -> unblockUser());
        btnRefresh.addActionListener(e -> loadUsers());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnUnblock);
        btnPanel.add(btnRefresh);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadUsers() {
        tableModel.setRowCount(0);
        UserDAO dao = new UserDAO();
        try {
            List<User> users = dao.getAllUsers();
            for (User u : users) {
                tableModel.addRow(new Object[]{
                    u.getId(),
                    u.getLogin(),
                    u.getRole(),
                    u.getLastName(),
                    u.getFirstName(),
                    u.getMiddleName() == null ? "" : u.getMiddleName(),
                    u.isBlocked()
                });
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка загрузки пользователей", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addUser() {
        String login = JOptionPane.showInputDialog(this, "Введите логин:");
        if (login == null || login.trim().isEmpty()) return;

        UserDAO dao = new UserDAO();
        try {
            if (dao.loginExists(login)) {
                JOptionPane.showMessageDialog(this, "Пользователь с таким логином уже существует!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            User newUser = new User();
            newUser.setLogin(login);
            newUser.setPassword("default123");   // временный пароль
            newUser.setRole("Швея");             // роль по умолчанию
            newUser.setLastName("Новый");
            newUser.setFirstName("Пользователь");
            newUser.setMiddleName(null);
            newUser.setMustChangePassword(true);
            dao.addUser(newUser);                // last_active_date установится автоматически (now())

            JOptionPane.showMessageDialog(this, "Пользователь добавлен!");
            loadUsers();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка добавления", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя для редактирования");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String currentLogin = (String) tableModel.getValueAt(selectedRow, 1);
        String currentRole = (String) tableModel.getValueAt(selectedRow, 2);
        String currentLastName = (String) tableModel.getValueAt(selectedRow, 3);
        String currentFirstName = (String) tableModel.getValueAt(selectedRow, 4);
        String currentMiddleName = (String) tableModel.getValueAt(selectedRow, 5);
        boolean currentlyBlocked = (boolean) tableModel.getValueAt(selectedRow, 6);

        if (currentMiddleName == null) currentMiddleName = "";

        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        String[] allRoles = {"Администратор", "Швея", "Вязальщица", "Фотограф", "Нейро-инженер"};
        JComboBox<String> cbRole = new JComboBox<>(allRoles);
        cbRole.setSelectedItem(currentRole);
        cbRole.setFont(fieldFont);

        JTextField tfLastName = new JTextField(currentLastName);
        tfLastName.setFont(fieldFont);
        setMaxLength(tfLastName, 50);

        JTextField tfFirstName = new JTextField(currentFirstName);
        tfFirstName.setFont(fieldFont);
        setMaxLength(tfFirstName, 50);

        JTextField tfMiddleName = new JTextField(currentMiddleName);
        tfMiddleName.setFont(fieldFont);
        setMaxLength(tfMiddleName, 50);

        JCheckBox cbBlocked = new JCheckBox("Заблокирован", currentlyBlocked);
        cbBlocked.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        JLabel lblRole = new JLabel("Роль:");
        lblRole.setFont(labelFont);
        panel.add(lblRole);
        panel.add(cbRole);

        JLabel lblLastName = new JLabel("Фамилия:");
        lblLastName.setFont(labelFont);
        panel.add(lblLastName);
        panel.add(tfLastName);

        JLabel lblFirstName = new JLabel("Имя:");
        lblFirstName.setFont(labelFont);
        panel.add(lblFirstName);
        panel.add(tfFirstName);

        JLabel lblMiddleName = new JLabel("Отчество:");
        lblMiddleName.setFont(labelFont);
        panel.add(lblMiddleName);
        panel.add(tfMiddleName);

        panel.add(new JLabel(""));
        panel.add(cbBlocked);

        int result = JOptionPane.showOptionDialog(
                this,
                panel,
                "Редактирование пользователя: " + currentLogin,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                new Object[]{"Подтвердить", "Отмена"},
                "Подтвердить");

        if (result != 0) return;

        String newRole = (String) cbRole.getSelectedItem();
        String newLastName = tfLastName.getText().trim();
        String newFirstName = tfFirstName.getText().trim();
        String newMiddleName = tfMiddleName.getText().trim();
        boolean blocked = cbBlocked.isSelected();

        if (newRole.isEmpty() || newLastName.isEmpty() || newFirstName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Поля «Роль», «Фамилия», «Имя» обязательны для заполнения!");
            return;
        }

        UserDAO dao = new UserDAO();
        try {
            User user = dao.findByLogin(currentLogin);
            if (user == null) {
                JOptionPane.showMessageDialog(this, "Пользователь не найден");
                return;
            }
            user.setRole(newRole);
            user.setLastName(newLastName);
            user.setFirstName(newFirstName);
            user.setMiddleName(newMiddleName.isEmpty() ? null : newMiddleName);
            user.setBlocked(blocked);
            dao.updateUser(user);
            JOptionPane.showMessageDialog(this, "Данные пользователя обновлены!");
            loadUsers();
        } catch (SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка обновления данных", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void unblockUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя для разблокировки");
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        UserDAO dao = new UserDAO();
        try {
            dao.unblockUserById(id);
            JOptionPane.showMessageDialog(this, "Пользователь разблокирован");
            loadUsers();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка разблокировки", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setMaxLength(JTextField field, int maxLength) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                int currentLength = fb.getDocument().getLength();
                int overLimit = (currentLength - length) + text.length() - maxLength;
                if (overLimit > 0) {
                    text = text.substring(0, text.length() - overLimit);
                }
                if (text.isEmpty() && length == 0) return;
                super.replace(fb, offset, length, text, attrs);
            }
        });
    }
}
