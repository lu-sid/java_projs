package ui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import java.awt.*;
import java.sql.*;

import db.DBConnection;

public class ViewWorkoutsFrame extends JFrame {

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

    private JTable table;

    private DefaultTableModel model;

    private JTextField searchField;

    private JComboBox<String> filterBox;

    private JLabel totalWorkoutLabel;
    private JLabel totalDurationLabel;
    private JLabel avgDurationLabel;

    public ViewWorkoutsFrame(int userId) {

        setTitle("Workout History");

        setSize(1250, 820);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BG_DARK);

        setLayout(new BorderLayout());

        // ================= MAIN =================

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
                new JLabel("WORKOUT HISTORY");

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
                        "Track your complete fitness journey"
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

        totalWorkoutLabel =
                createStatLabel("0");

        totalDurationLabel =
                createStatLabel("0 mins");

        avgDurationLabel =
                createStatLabel("0 mins");

        stats.add(
                createStatCard(
                        "Total Workouts",
                        totalWorkoutLabel
                )
        );

        stats.add(
                createStatCard(
                        "Total Duration",
                        totalDurationLabel
                )
        );

        stats.add(
                createStatCard(
                        "Average Duration",
                        avgDurationLabel
                )
        );

        main.add(stats);

        main.add(Box.createVerticalStrut(25));

        // ================= FILTER PANEL =================

        JPanel filterPanel =
                createCard();

        filterPanel.setLayout(
                new BorderLayout(15, 0)
        );

        searchField =
                new JTextField();

        searchField.setPreferredSize(
                new Dimension(300, 45)
        );

        styleField(searchField);

        filterBox =
                new JComboBox<>(
                        new String[]{
                                "All",
                                "Chest",
                                "Back",
                                "Legs",
                                "Cardio",
                                "Arms",
                                "Shoulders",
                                "Core"
                        }
                );

        styleCombo(filterBox);

        filterPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        filterPanel.add(
                filterBox,
                BorderLayout.EAST
        );

        main.add(filterPanel);

        main.add(Box.createVerticalStrut(22));

        // ================= TABLE CARD =================

        JPanel tablePanel =
                createCard();

        tablePanel.setLayout(
                new BorderLayout()
        );

        String[] cols = {
                "Exercise",
                "Sets",
                "Reps",
                "Duration",
                "Date"
        };

        model =
                new DefaultTableModel(cols, 0);

        table =
                new JTable(model);

        table.setRowHeight(48);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        table.setBackground(BG_PANEL);

        table.setForeground(TEXT);

        table.setGridColor(
                new Color(60, 60, 85)
        );

        table.setSelectionBackground(ACCENT);

        table.setSelectionForeground(Color.WHITE);

        table.setShowVerticalLines(false);

        table.setIntercellSpacing(
                new Dimension(0, 1)
        );

        JTableHeader headerTable =
                table.getTableHeader();

        headerTable.setPreferredSize(
                new Dimension(0, 50)
        );

        headerTable.setBackground(ACCENT);

        headerTable.setForeground(Color.WHITE);

        headerTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        headerTable.setBorder(null);

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(
                JLabel.CENTER
        );

        for(int i = 0;
            i < table.getColumnCount();
            i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBorder(null);

        scroll.getViewport()
                .setBackground(BG_PANEL);

        scroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        tablePanel.add(scroll);

        main.add(tablePanel);

        add(main);

        // ================= LOAD =================

        loadWorkouts(userId);

        // ================= SEARCH =================

        searchField.addKeyListener(
                new java.awt.event.KeyAdapter() {

                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ) {

                        filterTable();
                    }
                }
        );

        filterBox.addActionListener(
                e -> filterTable()
        );

        setVisible(true);
    }

    // ================= LOAD DATA =================

    private void loadWorkouts(int userId) {

        int totalWorkouts = 0;

        int totalDuration = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "SELECT * FROM workouts WHERE user_id=? ORDER BY date DESC"
                    );

            pst.setInt(1, userId);

            ResultSet rs =
                    pst.executeQuery();

            while(rs.next()) {

                String ex =
                        rs.getString(
                                "exercise_name"
                        );

                int sets =
                        rs.getInt("sets");

                int reps =
                        rs.getInt("reps");

                int duration =
                        rs.getInt("duration");

                Date date =
                        rs.getDate("date");

                model.addRow(
                        new Object[]{
                                ex,
                                sets,
                                reps,
                                duration + " mins",
                                date
                        }
                );

                totalWorkouts++;

                totalDuration += duration;
            }

            totalWorkoutLabel.setText(
                    String.valueOf(totalWorkouts)
            );

            totalDurationLabel.setText(
                    totalDuration + " mins"
            );

            if(totalWorkouts > 0) {

                avgDurationLabel.setText(
                        (totalDuration
                                / totalWorkouts)
                                + " mins"
                );
            }

        }

        catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e
            );
        }
    }

    // ================= FILTER =================

    private void filterTable() {

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        String search =
                searchField
                        .getText()
                        .trim();

        String filter =
                filterBox
                        .getSelectedItem()
                        .toString();

        RowFilter<DefaultTableModel, Object> rf =
                new RowFilter<>() {

                    public boolean include(
                            Entry<? extends DefaultTableModel,
                                    ? extends Object> entry
                    ) {

                        String exercise =
                                entry
                                        .getStringValue(0)
                                        .toLowerCase();

                        boolean matchesSearch =
                                exercise.contains(
                                        search.toLowerCase()
                                );

                        boolean matchesFilter =
                                filter.equals("All")
                                        ||
                                        exercise.contains(
                                                filter.toLowerCase()
                                        );

                        return matchesSearch
                                && matchesFilter;
                    }
                };

        sorter.setRowFilter(rf);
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
                        22,
                        22,
                        22,
                        22
                )
        );

        return p;
    }

    // ================= STAT CARD =================

    private JPanel createStatCard(
            String title,
            JLabel value
    ) {

        JPanel card =
                createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(MUTED);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        value.setForeground(TEXT);

        value.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        card.add(titleLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(value);

        return card;
    }

    private JLabel createStatLabel(
            String value
    ) {

        return new JLabel(value);
    }

    // ================= FIELD =================

    private void styleField(
            JTextField field
    ) {

        field.setBackground(BG_INPUT);

        field.setForeground(TEXT);

        field.setCaretColor(TEXT);

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        field.setBorder(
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
    }

    // ================= COMBO =================

    private void styleCombo(
            JComboBox<String> box
    ) {

        box.setPreferredSize(
                new Dimension(180, 45)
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

        box.setFocusable(false);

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
}