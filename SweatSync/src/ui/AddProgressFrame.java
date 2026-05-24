package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import service.ProgressService;

public class AddProgressFrame extends JFrame {

    // ================= COLORS =================

    private static final Color BG_DARK =
            new Color(10, 10, 18);

    private static final Color BG_PANEL =
            new Color(22, 22, 34);

    private static final Color BG_CARD =
            new Color(32, 32, 48);

    private static final Color BG_INPUT =
            new Color(42, 42, 62);

    private static final Color ACCENT_PURPLE =
            new Color(139, 92, 246);

    private static final Color ACCENT_PURPLE_GLOW =
            new Color(180, 140, 255);

    private static final Color ACCENT_GREEN =
            new Color(80, 250, 123);

    private static final Color ACCENT_RED =
            new Color(255, 95, 95);

    private static final Color TEXT_PRIMARY =
            new Color(245, 245, 255);

    private static final Color TEXT_MUTED =
            new Color(160, 160, 185);

    private static final Color BORDER_COLOR =
            new Color(70, 72, 100);

    // ================= VARIABLES =================

    private final ProgressService ps =
            new ProgressService();

    private final int userId;

    private JTextField weightField;
    private JTextField heightField;
    private JTextField noteField;

    private JLabel statCurrentVal;
    private JLabel statChangeVal;
    private JLabel statBmiVal;
    private JLabel statBmiCategory;

    private ChartPanel chartPanel;

    private JPanel historyList;

    private double heightCm = 0;

    private LocalDate selectedDate =
            LocalDate.now();

    private final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern(
                    "dd MMM yyyy"
            );

    // ================= CONSTRUCTOR =================

    public AddProgressFrame(int userId) {

        this.userId = userId;

        setTitle("Weight Progress Tracker");

        setSize(980, 900);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        getContentPane().setBackground(BG_DARK);

        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(BG_DARK);

        mainPanel.setLayout(
                new BoxLayout(
                        mainPanel,
                        BoxLayout.Y_AXIS
                )
        );

        mainPanel.setBorder(
                new EmptyBorder(
                        25,
                        25,
                        25,
                        25
                )
        );

        mainPanel.setPreferredSize(
                new Dimension(900, 1250)
        );

        mainPanel.add(buildHeader());

        mainPanel.add(Box.createVerticalStrut(22));

        mainPanel.add(buildStatsRow());

        mainPanel.add(Box.createVerticalStrut(18));

        mainPanel.add(buildEntryCard());

        mainPanel.add(Box.createVerticalStrut(18));

        mainPanel.add(buildChartCard());

        mainPanel.add(Box.createVerticalStrut(18));

        mainPanel.add(buildHistoryCard());

        JScrollPane scroll =
                new JScrollPane(mainPanel);

        scroll.setBorder(null);

        scroll.getViewport()
                .setBackground(BG_DARK);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        add(scroll);

        refreshAll();

        setVisible(true);
    }

    // ================= HEADER =================

    private JPanel buildHeader() {

        JPanel panel =
                new JPanel(new BorderLayout());

        panel.setBackground(BG_DARK);

        JPanel left =
                new JPanel();

        left.setBackground(BG_DARK);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel("WEIGHT PROGRESS");

        title.setForeground(TEXT_PRIMARY);

        title.setFont(
                new Font(
                        "Segoe UI Variable",
                        Font.BOLD,
                        38
                )
        );

        JLabel sub =
                new JLabel(
                        "Track your journey, one weigh-in at a time"
                );

        sub.setForeground(TEXT_MUTED);

        sub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        left.add(title);

        left.add(Box.createVerticalStrut(5));

        left.add(sub);

        panel.add(left, BorderLayout.WEST);

        return panel;
    }

    // ================= STATS =================

    private JPanel buildStatsRow() {

        JPanel row =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                16,
                                0
                        )
                );

        row.setBackground(BG_DARK);

        statCurrentVal =
                createStatValue("—");

        statChangeVal =
                createStatValue("—");

        statBmiVal =
                createStatValue("—");

        statBmiCategory =
                new JLabel(" ");

        row.add(
                buildStatCard(
                        "Current Weight",
                        statCurrentVal,
                        null
                )
        );

        row.add(
                buildStatCard(
                        "Total Change",
                        statChangeVal,
                        null
                )
        );

        row.add(
                buildStatCard(
                        "BMI",
                        statBmiVal,
                        statBmiCategory
                )
        );

        return row;
    }

    private JPanel buildStatCard(
            String title,
            JLabel value,
            JLabel sub
    ) {

        JPanel card =
                new RoundedPanel(
                        28,
                        BG_CARD
                );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        18,
                        20,
                        18,
                        20
                )
        );

        JLabel lbl =
                new JLabel(title);

        lbl.setForeground(TEXT_MUTED);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        card.add(lbl);

        card.add(Box.createVerticalStrut(10));

        card.add(value);

        if(sub != null) {

            sub.setForeground(ACCENT_GREEN);

            sub.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            12
                    )
            );

            card.add(Box.createVerticalStrut(4));

            card.add(sub);
        }

        return card;
    }

    private JLabel createStatValue(
            String text
    ) {

        JLabel lbl =
                new JLabel(text);

        lbl.setForeground(TEXT_PRIMARY);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        return lbl;
    }

    // ================= ENTRY CARD =================

    private JPanel buildEntryCard() {

        JPanel card =
                new RoundedPanel(
                        28,
                        BG_PANEL
                );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        20,
                        22,
                        20,
                        22
                )
        );

        card.add(sectionLabel("Log a Weigh-In"));

        card.add(Box.createVerticalStrut(14));

        JPanel row1 =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                14,
                                0
                        )
                );

        row1.setBackground(BG_PANEL);

        weightField =
                styledField("e.g. 74.5");

        heightField =
                styledField("e.g. 175");

        row1.add(
                fieldGroup(
                        "Weight (kg)",
                        weightField
                )
        );

        row1.add(
                fieldGroup(
                        "Height (cm)",
                        heightField
                )
        );

        card.add(row1);

        card.add(Box.createVerticalStrut(14));

        JPanel row2 =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                14,
                                0
                        )
                );

        row2.setBackground(BG_PANEL);

        JButton dateBtn =
                new JButton(
                        "📅  "
                                + selectedDate.format(DATE_FMT)
                );

        styleDateButton(dateBtn);

        dateBtn.addActionListener(
                e -> pickDate(dateBtn)
        );

        noteField =
                styledField(
                        "e.g. post-workout"
                );

        row2.add(
                fieldGroup(
                        "Date",
                        dateBtn
                )
        );

        row2.add(
                fieldGroup(
                        "Note",
                        noteField
                )
        );

        card.add(row2);

        card.add(Box.createVerticalStrut(18));

        JButton saveBtn =
                new JButton("SAVE ENTRY");

        saveBtn.setBackground(
                ACCENT_PURPLE
        );

        saveBtn.setForeground(Color.WHITE);

        saveBtn.setFocusPainted(false);

        saveBtn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        saveBtn.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        saveBtn.setPreferredSize(
                new Dimension(180, 50)
        );

        saveBtn.setMaximumSize(
                new Dimension(180, 50)
        );

        saveBtn.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                ACCENT_PURPLE_GLOW,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                12,
                                25,
                                12,
                                25
                        )
                )
        );

        saveBtn.addMouseListener(
                new MouseAdapter() {

                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        saveBtn.setBackground(
                                ACCENT_PURPLE_GLOW
                        );
                    }

                    public void mouseExited(
                            MouseEvent e
                    ) {

                        saveBtn.setBackground(
                                ACCENT_PURPLE
                        );
                    }
                }
        );

        saveBtn.addActionListener(
                e -> handleSave(dateBtn)
        );

        card.add(saveBtn);

        return card;
    }

    // ================= CHART CARD =================

    private JPanel buildChartCard() {

        JPanel card =
                new RoundedPanel(
                        28,
                        BG_PANEL
                );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        20,
                        22,
                        20,
                        22
                )
        );

        card.add(sectionLabel("Progress Chart"));

        card.add(Box.createVerticalStrut(14));

        chartPanel =
                new ChartPanel();

        chartPanel.setPreferredSize(
                new Dimension(760, 320)
        );

        card.add(chartPanel);

        return card;
    }

    // ================= HISTORY =================

    private JPanel buildHistoryCard() {

        JPanel card =
                new RoundedPanel(
                        28,
                        BG_PANEL
                );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        20,
                        22,
                        20,
                        22
                )
        );

        card.add(sectionLabel("History"));

        card.add(Box.createVerticalStrut(14));

        historyList =
                new JPanel();

        historyList.setBackground(BG_PANEL);

        historyList.setLayout(
                new BoxLayout(
                        historyList,
                        BoxLayout.Y_AXIS
                )
        );

        card.add(historyList);

        return card;
    }

    // ================= REFRESH =================

    private void refreshAll() {

        List<double[]> entries =
                ps.getWeightHistory(userId);

        updateStats(entries);

        chartPanel.setData(entries);

        chartPanel.repaint();

        updateHistory(entries);
    }

    // ================= STATS UPDATE =================

    private void updateStats(
            List<double[]> entries
    ) {

        if(entries == null
                || entries.isEmpty()) {

            statCurrentVal.setText("—");

            statChangeVal.setText("—");

            statBmiVal.setText("—");

            statBmiCategory.setText(" ");

            return;
        }

        double latest =
                entries.get(
                        entries.size() - 1
                )[0];

        double first =
                entries.get(0)[0];

        double diff =
                latest - first;

        statCurrentVal.setText(
                String.format(
                        "%.1f kg",
                        latest
                )
        );

        statChangeVal.setText(
                String.format(
                        "%+.1f kg",
                        diff
                )
        );

        statChangeVal.setForeground(
                diff > 0
                        ? ACCENT_RED
                        : diff < 0
                        ? ACCENT_GREEN
                        : TEXT_PRIMARY
        );

        if(heightCm > 0) {

            double bmi =
                    latest /
                            Math.pow(
                                    heightCm / 100.0,
                                    2
                            );

            statBmiVal.setText(
                    String.format(
                            "%.1f",
                            bmi
                    )
            );

            if(bmi < 18.5) {

                statBmiCategory.setText(
                        "Underweight"
                );

            } else if(bmi < 25) {

                statBmiCategory.setText(
                        "Normal"
                );

            } else if(bmi < 30) {

                statBmiCategory.setText(
                        "Overweight"
                );

            } else {

                statBmiCategory.setText(
                        "Obese"
                );
            }

        } else {

            statBmiVal.setText("—");

            statBmiCategory.setText(
                    "Enter height"
            );
        }
    }

    // ================= HISTORY UPDATE =================

    private void updateHistory(
            List<double[]> entries
    ) {

        historyList.removeAll();

        if(entries == null
                || entries.isEmpty()) {

            JLabel empty =
                    new JLabel(
                            "No entries yet"
                    );

            empty.setForeground(
                    TEXT_MUTED
            );

            historyList.add(empty);

            return;
        }

        for(int i = entries.size() - 1;
            i >= 0;
            i--) {

            double[] entry =
                    entries.get(i);

            double weight =
                    entry[0];

            String date =
                    entry.length > 1
                            ? LocalDate.ofEpochDay(
                            (long) entry[1]
                    ).format(DATE_FMT)
                            : "—";

            JPanel row =
                    new RoundedPanel(
                            20,
                            BG_CARD
                    );

            row.setLayout(
                    new BorderLayout()
            );

            row.setBorder(
                    new EmptyBorder(
                            14,
                            16,
                            14,
                            16
                    )
            );

            JLabel left =
                    new JLabel(date);

            left.setForeground(
                    TEXT_MUTED
            );

            JLabel right =
                    new JLabel(
                            String.format(
                                    "%.1f kg",
                                    weight
                            )
                    );

            right.setForeground(
                    TEXT_PRIMARY
            );

            right.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            14
                    )
            );

            row.add(
                    left,
                    BorderLayout.WEST
            );

            row.add(
                    right,
                    BorderLayout.EAST
            );

            historyList.add(row);

            historyList.add(
                    Box.createVerticalStrut(8)
            );
        }

        historyList.revalidate();

        historyList.repaint();
    }

    // ================= HELPERS =================

    private JLabel sectionLabel(
            String text
    ) {

        JLabel lbl =
                new JLabel(
                        text.toUpperCase()
                );

        lbl.setForeground(TEXT_MUTED);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        return lbl;
    }

    private JTextField styledField(
            String placeholder
    ) {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        field.setBackground(
                BG_INPUT
        );

        field.setForeground(
                TEXT_MUTED
        );

        field.setCaretColor(
                TEXT_PRIMARY
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                BORDER_COLOR,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                10,
                                14,
                                10,
                                14
                        )
                )
        );

        field.setText(placeholder);

        field.addFocusListener(
                new FocusAdapter() {

                    public void focusGained(
                            FocusEvent e
                    ) {

                        if(field.getText()
                                .equals(placeholder)) {

                            field.setText("");

                            field.setForeground(
                                    TEXT_PRIMARY
                            );
                        }
                    }

                    public void focusLost(
                            FocusEvent e
                    ) {

                        if(field.getText()
                                .trim()
                                .isEmpty()) {

                            field.setText(
                                    placeholder
                            );

                            field.setForeground(
                                    TEXT_MUTED
                            );
                        }
                    }
                }
        );

        return field;
    }

    private JPanel fieldGroup(
            String label,
            JComponent field
    ) {

        JPanel panel =
                new JPanel();

        panel.setBackground(BG_PANEL);

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel lbl =
                new JLabel(label);

        lbl.setForeground(TEXT_MUTED);

        lbl.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        panel.add(lbl);

        panel.add(Box.createVerticalStrut(6));

        panel.add(field);

        return panel;
    }

    private void styleDateButton(
            JButton btn
    ) {

        btn.setBackground(BG_INPUT);

        btn.setForeground(TEXT_PRIMARY);

        btn.setFocusPainted(false);

        btn.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        btn.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                BORDER_COLOR,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                10,
                                14,
                                10,
                                14
                        )
                )
        );
    }

    private void handleSave(
            JButton dateBtn
    ) {

        try {

            String weightText =
                    weightField.getText()
                            .trim();

            double weight =
                    Double.parseDouble(weightText);

            String hText =
                    heightField.getText()
                            .trim();

            if(!hText.isEmpty()
                    && !hText.equals("e.g. 175")) {

                heightCm =
                        Double.parseDouble(hText);
            }

            ps.addWeight(
                    userId,
                    weight
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Entry Saved!"
            );

            weightField.setText("");

            heightField.setText("");

            noteField.setText("");

            selectedDate =
                    LocalDate.now();

            dateBtn.setText(
                    "📅  "
                            + selectedDate.format(DATE_FMT)
            );

            refreshAll();

        }

        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid values entered."
            );
        }
    }

    private void pickDate(
            JButton btn
    ) {

        JSpinner spinner =
                new JSpinner(
                        new SpinnerDateModel()
                );

        spinner.setEditor(
                new JSpinner.DateEditor(
                        spinner,
                        "dd/MM/yyyy"
                )
        );

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        spinner,
                        "Select Date",
                        JOptionPane.OK_CANCEL_OPTION
                );

        if(result == JOptionPane.OK_OPTION) {

            java.util.Date date =
                    (java.util.Date)
                            spinner.getValue();

            selectedDate =
                    date.toInstant()
                            .atZone(
                                    java.time.ZoneId
                                            .systemDefault()
                            )
                            .toLocalDate();

            btn.setText(
                    "📅  "
                            + selectedDate.format(
                            DATE_FMT
                    )
            );
        }
    }

    // ================= ROUNDED PANEL =================

    static class RoundedPanel
            extends JPanel {

        private final int radius;

        private final Color bg;

        RoundedPanel(
                int radius,
                Color bg
        ) {

            this.radius = radius;

            this.bg = bg;

            setOpaque(false);
        }

        protected void paintComponent(
                Graphics g
        ) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(bg);

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // ================= MODERN CHART =================

    class ChartPanel extends JPanel {

        private List<double[]> data;

        void setData(
                List<double[]> data
        ) {

            this.data = data;
        }

        ChartPanel() {

            setOpaque(false);
        }

        protected void paintComponent(
                Graphics g
        ) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();

            int h = getHeight();

            int pad = 50;

            // BACKGROUND GRID

            g2.setColor(
                    new Color(
                            255,
                            255,
                            255,
                            18
                    )
            );

            for(int i = 0;
                i < 5;
                i++) {

                int y =
                        pad
                                + i
                                * (h - pad * 2)
                                / 4;

                g2.drawLine(
                        pad,
                        y,
                        w - pad,
                        y
                );
            }

            if(data == null
                    || data.size() < 2) {

                g2.setColor(TEXT_MUTED);

                g2.setFont(
                        new Font(
                                "Segoe UI",
                                Font.PLAIN,
                                15
                        )
                );

                g2.drawString(
                        "Add at least 2 entries to show chart",
                        180,
                        h / 2
                );

                g2.dispose();

                return;
            }

            double min =
                    data.stream()
                            .mapToDouble(
                                    e -> e[0]
                            )
                            .min()
                            .orElse(0);

            double max =
                    data.stream()
                            .mapToDouble(
                                    e -> e[0]
                            )
                            .max()
                            .orElse(1);

            double range =
                    max - min;

            if(range == 0)
                range = 1;

            int n =
                    data.size();

            // AREA GRADIENT

            Path2D area =
                    new Path2D.Double();

            Path2D line =
                    new Path2D.Double();

            for(int i = 0;
                i < n;
                i++) {

                double value =
                        data.get(i)[0];

                int x =
                        pad
                                + i
                                * (w - pad * 2)
                                / (n - 1);

                int y =
                        h - pad
                                - (int)
                                (
                                        (value - min)
                                                / range
                                                * (h - pad * 2)
                                );

                if(i == 0) {

                    line.moveTo(x, y);

                    area.moveTo(x, h - pad);

                    area.lineTo(x, y);

                } else {

                    line.lineTo(x, y);

                    area.lineTo(x, y);
                }
            }

            area.lineTo(
                    w - pad,
                    h - pad
            );

            area.closePath();

            GradientPaint gp =
                    new GradientPaint(
                            0,
                            pad,
                            new Color(
                                    139,
                                    92,
                                    246,
                                    130
                            ),
                            0,
                            h,
                            new Color(
                                    139,
                                    92,
                                    246,
                                    0
                            )
                    );

            g2.setPaint(gp);

            g2.fill(area);

            // GLOW LINE

            g2.setStroke(
                    new BasicStroke(
                            8f,
                            BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND
                    )
            );

            g2.setColor(
                    new Color(
                            180,
                            140,
                            255,
                            70
                    )
            );

            g2.draw(line);

            // MAIN LINE

            g2.setStroke(
                    new BasicStroke(
                            3.5f,
                            BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND
                    )
            );

            g2.setColor(
                    ACCENT_PURPLE
            );

            g2.draw(line);

            // POINTS

            for(int i = 0;
                i < n;
                i++) {

                double value =
                        data.get(i)[0];

                int x =
                        pad
                                + i
                                * (w - pad * 2)
                                / (n - 1);

                int y =
                        h - pad
                                - (int)
                                (
                                        (value - min)
                                                / range
                                                * (h - pad * 2)
                                );

                // glow

                g2.setColor(
                        new Color(
                                180,
                                140,
                                255,
                                90
                        )
                );

                g2.fillOval(
                        x - 8,
                        y - 8,
                        16,
                        16
                );

                // point

                g2.setColor(
                        ACCENT_PURPLE
                );

                g2.fillOval(
                        x - 5,
                        y - 5,
                        10,
                        10
                );

                g2.setColor(Color.WHITE);

                g2.fillOval(
                        x - 2,
                        y - 2,
                        4,
                        4
                );
            }

            g2.dispose();
        }
    }
}