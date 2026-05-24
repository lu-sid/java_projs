package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import service.UserService;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        // FRAME
        setTitle("SweatSync Register");
        setSize(450, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);

        // BACKGROUND
        getContentPane().setBackground(
                new Color(24, 24, 36)
        );

        // MAIN PANEL
        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBounds(30, 30, 370, 290);

        panel.setBackground(
                new Color(40, 42, 54)
        );

        add(panel);

        // TITLE
        JLabel title = new JLabel(
                "Create Account"
        );

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );

        title.setForeground(
                new Color(80, 250, 123)
        );

        title.setBounds(70, 20, 260, 40);

        panel.add(title);

        // USERNAME LABEL
        JLabel userLabel = new JLabel(
                "Username"
        );

        userLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        userLabel.setForeground(Color.WHITE);

        userLabel.setBounds(
                40,
                90,
                100,
                20
        );

        panel.add(userLabel);

        // PASSWORD LABEL
        JLabel passLabel = new JLabel(
                "Password"
        );

        passLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        passLabel.setForeground(Color.WHITE);

        passLabel.setBounds(
                40,
                160,
                100,
                20
        );

        panel.add(passLabel);

        // USERNAME FIELD
        JTextField user = new JTextField();

        user.setBounds(
                40,
                115,
                280,
                40
        );

        user.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        user.setBackground(
                new Color(68, 71, 90)
        );

        user.setForeground(Color.WHITE);

        user.setCaretColor(Color.WHITE);

        user.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10
                )
        );

        panel.add(user);

        // PASSWORD FIELD
        JPasswordField pass =
                new JPasswordField();

        pass.setBounds(
                40,
                185,
                280,
                40
        );

        pass.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        pass.setBackground(
                new Color(68, 71, 90)
        );

        pass.setForeground(Color.WHITE);

        pass.setCaretColor(Color.WHITE);

        pass.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10
                )
        );

        panel.add(pass);

        // REGISTER BUTTON
        JButton register =
                new JButton("REGISTER");

        register.setBounds(
                95,
                240,
                180,
                45
        );

        register.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        register.setBackground(
                new Color(80, 250, 123)
        );

        register.setForeground(Color.BLACK);

        register.setFocusPainted(false);

        register.setBorderPainted(false);

        register.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        // HOVER EFFECT
        register.addMouseListener(
                new MouseAdapter() {

                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        register.setBackground(
                                new Color(100, 255, 140)
                        );
                    }

                    public void mouseExited(
                            MouseEvent e
                    ) {

                        register.setBackground(
                                new Color(80, 250, 123)
                        );
                    }
                }
        );

        panel.add(register);

        // USER SERVICE
        UserService us =
                new UserService();

        // BUTTON ACTION
        register.addActionListener(e -> {

            String username =
                    user.getText();

            String password =
                    String.valueOf(
                            pass.getPassword()
                    );

            boolean success =
                    us.register(
                            username,
                            password
                    );

            if(success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful!"
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Failed!"
                );
            }
        });

        setVisible(true);
    }
}