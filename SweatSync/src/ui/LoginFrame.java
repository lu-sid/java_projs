package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import service.UserService;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        // FRAME
        setTitle("SweatSync");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // MAIN BACKGROUND
        getContentPane().setBackground(new Color(24, 24, 36));

        // MAIN PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(25, 25, 385, 330);
        panel.setBackground(new Color(40, 42, 54));

        // TITLE
        JLabel title = new JLabel("SweatSync");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(189, 147, 249));
        title.setBounds(105, 20, 250, 40);

        // SUBTITLE
        JLabel subtitle = new JLabel("Track Your Fitness Journey");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(180, 180, 180));
        subtitle.setBounds(100, 60, 220, 20);

        // USERNAME LABEL
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(40, 105, 100, 20);

        // PASSWORD LABEL
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(40, 175, 100, 20);

        // USERNAME FIELD
        JTextField user = new JTextField();
        user.setBounds(40, 130, 300, 40);
        user.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        user.setBackground(new Color(68, 71, 90));
        user.setForeground(Color.WHITE);
        user.setCaretColor(Color.WHITE);
        user.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // PASSWORD FIELD
        JPasswordField pass = new JPasswordField();
        pass.setBounds(40, 200, 300, 40);
        pass.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        pass.setBackground(new Color(68, 71, 90));
        pass.setForeground(Color.WHITE);
        pass.setCaretColor(Color.WHITE);
        pass.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // LOGIN BUTTON
        JButton login = new JButton("LOGIN");
        login.setBounds(40, 270, 130, 45);
        login.setFont(new Font("Segoe UI", Font.BOLD, 14));
        login.setBackground(new Color(98, 114, 164));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setBorderPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // REGISTER BUTTON
        JButton reg = new JButton("REGISTER");
        reg.setBounds(210, 270, 130, 45);
        reg.setFont(new Font("Segoe UI", Font.BOLD, 14));
        reg.setBackground(new Color(80, 250, 123));
        reg.setForeground(Color.BLACK);
        reg.setFocusPainted(false);
        reg.setBorderPainted(false);
        reg.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // LOGIN HOVER EFFECT
        login.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                login.setBackground(new Color(120, 134, 199));
            }

            public void mouseExited(MouseEvent e) {
                login.setBackground(new Color(98, 114, 164));
            }
        });

        // REGISTER HOVER EFFECT
        reg.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                reg.setBackground(new Color(100, 255, 140));
            }

            public void mouseExited(MouseEvent e) {
                reg.setBackground(new Color(80, 250, 123));
            }
        });

        // ADD COMPONENTS TO PANEL
        panel.add(title);
        panel.add(subtitle);

        panel.add(userLabel);
        panel.add(passLabel);

        panel.add(user);
        panel.add(pass);

        panel.add(login);
        panel.add(reg);

        // ADD PANEL TO FRAME
        add(panel);

        // USER SERVICE
        UserService us = new UserService();

        // LOGIN ACTION
        login.addActionListener(e -> {

            int id = us.login(
                    user.getText(),
                    String.valueOf(pass.getPassword())
            );

            if (id != -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!"
                );

                new DashboardFrame(id);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }
        });

        // REGISTER ACTION
        reg.addActionListener(e -> new RegisterFrame());

        setVisible(true);
    }
}