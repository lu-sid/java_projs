package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

import service.WorkoutService;

public class AddWorkoutFrame extends JFrame {

    // COLORS
    private static final Color BG_DARK =
            new Color(12, 12, 20);

    private static final Color BG_PANEL =
            new Color(24, 24, 36);

    private static final Color BG_INPUT =
            new Color(35, 35, 50);

    private static final Color ACCENT =
            new Color(139, 92, 246);

    private static final Color ACCENT_HOVER =
            new Color(167, 139, 250);

    private static final Color TEXT =
            new Color(245, 245, 255);

    private static final Color MUTED =
            new Color(170, 170, 190);

    private JTextField exerciseField;
    private JTextField setsField;
    private JTextField repsField;
    private JTextField durationField;

    private JComboBox<String> categoryBox;
    private JComboBox<String> levelBox;

    private JLabel caloriesLabel;
    private JLabel tipsLabel;

    public AddWorkoutFrame(int userId) {

        setTitle("Workout Dashboard");

        setSize(950, 850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BG_DARK);

        setLayout(new BorderLayout());

        JPanel main = new JPanel();

        main.setBackground(BG_DARK);

        main.setLayout(
                new BoxLayout(main, BoxLayout.Y_AXIS)
        );

        main.setBorder(
                new EmptyBorder(25, 25, 25, 25)
        );

        // ================= HEADER =================

        JPanel header = new JPanel();

        header.setBackground(BG_DARK);

        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS)
        );

        JLabel title =
                new JLabel("WORKOUT DASHBOARD");

        title.setForeground(TEXT);

        title.setFont(
                new Font(
                        "Segoe UI Variable",
                        Font.BOLD,
                        38
                )
        );

        JLabel sub =
                new JLabel(
                        "Track your fitness journey in style"
                );

        sub.setForeground(MUTED);

        sub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        header.add(title);

        header.add(Box.createVerticalStrut(5));

        header.add(sub);

        main.add(header);

        main.add(Box.createVerticalStrut(25));

        // ================= STATS =================

        JPanel stats =
                new JPanel(
                        new GridLayout(1, 3, 18, 0)
                );

        stats.setBackground(BG_DARK);

        stats.add(
                createStatCard(
                        "12",
                        "Workouts"
                )
        );

        stats.add(
                createStatCard(
                        "480",
                        "Calories"
                )
        );

        stats.add(
                createStatCard(
                        "5 Days",
                        "Streak"
                )
        );

        main.add(stats);

        main.add(Box.createVerticalStrut(25));

        // ================= FORM CARD =================

        JPanel form = createCard();

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS)
        );

        exerciseField =
                styledField();

        setsField =
                styledField();

        repsField =
                styledField();

        durationField =
                styledField();

        categoryBox = new JComboBox<>(
                new String[]{
                        "Chest",
                        "Back",
                        "Legs",
                        "Shoulders",
                        "Arms",
                        "Cardio",
                        "Core",
                        "Full Body"
                }
        );

        levelBox = new JComboBox<>(
                new String[]{
                        "Beginner",
                        "Intermediate",
                        "Advanced"
                }
        );

        styleCombo(categoryBox);
        styleCombo(levelBox);

        form.add(section("Exercise Name"));
        form.add(exerciseField);

        form.add(Box.createVerticalStrut(18));

        form.add(section("Workout Category"));
        form.add(categoryBox);

        form.add(Box.createVerticalStrut(18));

        form.add(section("Difficulty Level"));
        form.add(levelBox);

        form.add(Box.createVerticalStrut(18));

        form.add(section("Workout Details"));

JPanel detailsPanel =
        new JPanel(
                new GridLayout(1, 3, 15, 0)
        );

detailsPanel.setBackground(BG_PANEL);

detailsPanel.add(
        fieldGroup("Sets", setsField)
);

detailsPanel.add(
        fieldGroup("Reps", repsField)
);

detailsPanel.add(
        fieldGroup(
                "Duration (mins)",
                durationField
        )
);

form.add(detailsPanel);

        main.add(form);

        main.add(Box.createVerticalStrut(22));

        // ================= SUMMARY CARD =================

        JPanel summary = createCard();

        summary.setLayout(
                new BoxLayout(summary, BoxLayout.Y_AXIS)
        );

        JLabel summaryTitle =
                new JLabel("Workout Summary");

        summaryTitle.setForeground(TEXT);

        summaryTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        caloriesLabel =
                new JLabel(
                        "Estimated Calories: 0 kcal"
                );

        caloriesLabel.setForeground(TEXT);

        caloriesLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        tipsLabel =
                new JLabel(
                        "Tip: Stay consistent!"
                );

        tipsLabel.setForeground(MUTED);

        tipsLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        summary.add(summaryTitle);

        summary.add(Box.createVerticalStrut(15));

        summary.add(caloriesLabel);

        summary.add(Box.createVerticalStrut(10));

        summary.add(tipsLabel);

        main.add(summary);

        main.add(Box.createVerticalStrut(30));

        // ================= BUTTON =================

        JButton save =
                new JButton("SAVE WORKOUT");

        save.setPreferredSize(
                new Dimension(250, 58)
        );

        save.setMaximumSize(
                new Dimension(250, 58)
        );

        save.setBackground(ACCENT);

        save.setForeground(Color.WHITE);

        save.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        17
                )
        );

        save.setFocusPainted(false);

        save.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        save.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(190, 170, 255),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                14,
                                25,
                                14,
                                25
                        )
                )
        );

        save.addMouseListener(
                new MouseAdapter() {

                    public void mouseEntered(MouseEvent e) {

                        save.setBackground(
                                ACCENT_HOVER
                        );
                    }

                    public void mouseExited(MouseEvent e) {

                        save.setBackground(
                                ACCENT
                        );
                    }
                }
        );

        JPanel btnWrap = new JPanel();

        btnWrap.setBackground(BG_DARK);

        btnWrap.add(save);

        main.add(btnWrap);

        // ================= SCROLL =================

        JScrollPane scroll =
                new JScrollPane(main);

        scroll.setBorder(null);

        scroll.getViewport()
                .setBackground(BG_DARK);

        scroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        add(scroll);

        // ================= LIVE UPDATES =================

        KeyAdapter liveUpdate =
                new KeyAdapter() {

                    public void keyReleased(KeyEvent e) {

                        updateSummary();
                    }
                };

        setsField.addKeyListener(liveUpdate);

        repsField.addKeyListener(liveUpdate);

        durationField.addKeyListener(liveUpdate);

        categoryBox.addActionListener(
                e -> updateTips()
        );

        updateTips();

        // ================= SAVE =================

        WorkoutService ws =
                new WorkoutService();

        save.addActionListener(e -> {

            try {

                String ex =
                        exerciseField.getText().trim();

                int sets =
                        Integer.parseInt(
                                setsField.getText().trim()
                        );

                int reps =
                        Integer.parseInt(
                                repsField.getText().trim()
                        );

                int duration =
                        Integer.parseInt(
                                durationField.getText().trim()
                        );

                if(ex.isEmpty()) {

                    throw new Exception();
                }

                ws.addWorkout(
                        userId,
                        ex,
                        sets,
                        reps,
                        duration
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Workout Saved Successfully!"
                );

                exerciseField.setText("");

                setsField.setText("");

                repsField.setText("");

                durationField.setText("");

                updateSummary();

            }

            catch(Exception error) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid details!"
                );
            }
        });

        setVisible(true);
    }

    // ================= CARD =================

    private JPanel createCard() {

        JPanel p = new JPanel() {

            protected void paintComponent(Graphics g) {

                Graphics2D g2 =
                        (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(BG_PANEL);

                g2.fillRoundRect(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        30,
                        30
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        p.setOpaque(false);

        p.setBorder(
                new EmptyBorder(
                        25,
                        25,
                        25,
                        25
                )
        );

        return p;
    }

    // ================= STAT CARD =================

    private JPanel createStatCard(
            String value,
            String label
    ) {

        JPanel card = createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel val =
                new JLabel(value);

        val.setForeground(TEXT);

        val.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        JLabel lbl =
                new JLabel(label);

        lbl.setForeground(MUTED);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        card.add(val);

        card.add(Box.createVerticalStrut(5));

        card.add(lbl);

        return card;
    }

    // ================= LABELS =================

    private JLabel section(String text) {

        JLabel lbl =
                new JLabel(text);

        lbl.setForeground(MUTED);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        lbl.setBorder(
                new EmptyBorder(
                        0,
                        0,
                        8,
                        0
                )
        );

        return lbl;
    }

    // ================= TEXTFIELDS =================

    private JTextField styledField() {

        JTextField f =
                new JTextField();

        f.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        f.setBackground(BG_INPUT);

        f.setForeground(TEXT);

        f.setCaretColor(TEXT);

        f.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        f.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(
                                        80,
                                        80,
                                        110
                                ),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                12,
                                15,
                                12,
                                15
                        )
                )
        );

        return f;
    }

    // ================= COMBO =================

    private void styleCombo(
            JComboBox<String> box
    ) {

        box.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        box.setBackground(BG_INPUT);

        box.setForeground(TEXT);

        box.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        box.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                80,
                                80,
                                110
                        ),
                        1,
                        true
                )
        );
    }
// ================= FIELD GROUP =================

private JPanel fieldGroup(
        String label,
        JTextField field
) {

    JPanel panel = new JPanel();

    panel.setBackground(BG_PANEL);

    panel.setLayout(
            new BoxLayout(
                    panel,
                    BoxLayout.Y_AXIS
            )
    );

    JLabel lbl =
            new JLabel(label);

    lbl.setForeground(MUTED);

    lbl.setFont(
            new Font(
                    "Segoe UI",
                    Font.PLAIN,
                    13
            )
    );

    lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

    field.setAlignmentX(Component.LEFT_ALIGNMENT);

    panel.add(lbl);

    panel.add(Box.createVerticalStrut(6));

    panel.add(field);

    return panel;
}

// ================= SUMMARY =================

private void updateSummary() {
    // ================= SUMMARY =================

    private void updateSummary() {

        try {

            int duration =
                    Integer.parseInt(
                            durationField
                                    .getText()
                                    .trim()
                    );

            String level =
                    (String)
                            levelBox
                                    .getSelectedItem();

            int multiplier = 5;

            if(level.equals("Intermediate"))
                multiplier = 8;

            if(level.equals("Advanced"))
                multiplier = 12;

            int calories =
                    duration * multiplier;

            caloriesLabel.setText(
                    "Estimated Calories: "
                            + calories
                            + " kcal"
            );
        }

        catch(Exception e) {

            caloriesLabel.setText(
                    "Estimated Calories: 0 kcal"
            );
        }
    }

    // ================= TIPS =================

    private void updateTips() {

        String category =
                (String)
                        categoryBox
                                .getSelectedItem();

        String tip =
                "Stay consistent!";

        switch(category) {

            case "Legs":
                tip =
                        "Hydrate properly after leg day.";
                break;

            case "Cardio":
                tip =
                        "Maintain steady breathing.";
                break;

            case "Chest":
                tip =
                        "Focus on controlled movements.";
                break;

            case "Back":
                tip =
                        "Avoid rounding your spine.";
                break;

            case "Shoulders":
                tip =
                        "Warm up your rotator cuffs.";
                break;
        }

        tipsLabel.setText(
                "Tip: " + tip
        );
    }
}