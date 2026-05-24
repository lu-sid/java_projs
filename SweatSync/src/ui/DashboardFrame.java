package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.*;

import db.DBConnection;

public class DashboardFrame extends JFrame {

    // ── Palette ──────────────────────────────────────────────────────────────
    private static final Color BG_DEEP    = new Color(8,  9, 18);
    private static final Color BG_MID     = new Color(14, 16, 30);
    private static final Color CARD_BG    = new Color(20, 22, 40);
    private static final Color CARD_BORDER= new Color(45, 48, 75);
    private static final Color SIDEBAR_BG = new Color(10, 11, 21);

    private static final Color VIOLET     = new Color(139, 92, 246);
    private static final Color VIOLET_DIM = new Color(100, 65, 200);
    private static final Color EMERALD    = new Color(52, 211, 153);
    private static final Color AMBER      = new Color(251, 191, 36);
    private static final Color ROSE       = new Color(251, 113, 133);
    private static final Color CYAN_SOFT  = new Color(103, 232, 249);

    private static final Color TEXT_PRIMARY   = new Color(240, 240, 255);
    private static final Color TEXT_SECONDARY = new Color(148, 150, 180);
    private static final Color TEXT_MUTED     = new Color(80,  83, 110);

    // ── Fonts ─────────────────────────────────────────────────────────────────
    private static final Font FONT_HERO    = new Font("Segoe UI", Font.BOLD,  40);
    private static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD,  22);
    private static final Font FONT_LABEL   = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_VALUE   = new Font("Segoe UI", Font.BOLD,  36);
    private static final Font FONT_SIDEBAR = new Font("Segoe UI", Font.BOLD,  15);
    private static final Font FONT_TINY    = new Font("Segoe UI", Font.PLAIN, 12);

    public DashboardFrame(int userId) {
        setTitle("SweatSync — Dashboard");
        setSize(1480, 900);
        setMinimumSize(new Dimension(1200, 750));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_DEEP);

        add(buildSidebar(userId), BorderLayout.WEST);
        add(buildMain(userId),    BorderLayout.CENTER);
        setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  SIDEBAR
    // ═══════════════════════════════════════════════════════════════════════
    private JPanel buildSidebar(int userId) {

        JPanel sidebar = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // subtle vertical gradient
                GradientPaint gp = new GradientPaint(0, 0, SIDEBAR_BG,
                        0, getHeight(), new Color(12, 10, 24));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // right border accent line
                g2.setColor(new Color(40, 38, 65));
                g2.drawLine(getWidth()-1, 0, getWidth()-1, getHeight());
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(250, 900));
        sidebar.setOpaque(false);

        // ── Logo ──────────────────────────────────────────────────────────
        JLabel logo = new JLabel("SweatSync");
        logo.setForeground(new Color(210, 180, 255));
        logo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        logo.setBounds(28, 38, 200, 36);
        sidebar.add(logo);

        JLabel tagline = new JLabel("FITNESS ANALYTICS");
        tagline.setForeground(TEXT_MUTED);
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        tagline.setBounds(30, 78, 180, 16);
        sidebar.add(tagline);

        // thin divider under logo
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(35, 35, 58));
        sep.setBounds(20, 106, 210, 1);
        sidebar.add(sep);

        // ── Nav Buttons ───────────────────────────────────────────────────
        String[][] navItems = {
                {"Dashboard",      "◈"},
                {"Add Workout",    "＋"},
                {"Workout History","≡"},
                {"Update Weight",  "⬡"},
        };
        int[] ys = {130, 195, 260, 325};

        // highlight first button (Dashboard) as active
        for (int i = 0; i < navItems.length; i++) {
            boolean active = (i == 0);
            JButton btn = createSidebarButton(navItems[i][0], navItems[i][1], ys[i], active);
            final int idx = i;
            btn.addActionListener(e -> {
                if (idx == 1) new AddWorkoutFrame(userId);
                else if (idx == 2) new ViewWorkoutsFrame(userId);
                else if (idx == 3) new AddProgressFrame(userId);
            });
            sidebar.add(btn);
        }

        // ── Logout at bottom ──────────────────────────────────────────────
        JButton logout = createSidebarButton("Logout", "⏻", 760, false);
        logout.setForeground(new Color(180, 100, 120));
        logout.addActionListener(e -> { dispose(); new LoginFrame(); });
        sidebar.add(logout);

        // ── User badge at very bottom ─────────────────────────────────────
        JPanel badge = buildUserBadge(userId);
        badge.setBounds(14, 820, 222, 48);
        sidebar.add(badge);

        return sidebar;
    }

    private JButton createSidebarButton(String text, String icon, int y, boolean active) {
        JButton btn = new JButton(icon + "  " + text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (active) {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(80, 40, 160),
                            getWidth(), 0, new Color(50, 20, 120));
                    g2.setPaint(gp);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    g2.setColor(new Color(160, 120, 255, 80));
                    g2.setStroke(new BasicStroke(1));
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(30, 32, 55));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBounds(14, y, 222, 46);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setForeground(active ? Color.WHITE : TEXT_SECONDARY);
        btn.setFont(FONT_SIDEBAR);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(0);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (!active) btn.setForeground(TEXT_PRIMARY);
                btn.repaint();
            }
            public void mouseExited(MouseEvent e) {
                if (!active) btn.setForeground(TEXT_SECONDARY);
                btn.repaint();
            }
        });
        return btn;
    }

    private JPanel buildUserBadge(int userId) {
        JPanel badge = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(25, 27, 48));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(CARD_BORDER);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
                // avatar circle
                g2.setColor(VIOLET_DIM);
                g2.fillOval(10, 8, 32, 32);
                g2.setColor(new Color(200, 180, 255));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2.drawString("U", 22, 29);
                g2.dispose();
            }
        };
        JLabel name = new JLabel("User #" + userId);
        name.setForeground(TEXT_PRIMARY);
        name.setFont(new Font("Segoe UI", Font.BOLD, 13));
        name.setBounds(50, 6, 150, 18);
        JLabel role = new JLabel("Member");
        role.setForeground(TEXT_MUTED);
        role.setFont(FONT_TINY);
        role.setBounds(50, 26, 100, 14);
        badge.add(name);
        badge.add(role);
        return badge;
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  MAIN CONTENT
    // ═══════════════════════════════════════════════════════════════════════
    private JPanel buildMain(int userId) {
        JPanel main = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, BG_DEEP,
                        getWidth(), getHeight(), new Color(10, 8, 22));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // decorative subtle radial glow top-right
                RadialGradientPaint rg = new RadialGradientPaint(
                        new Point2D.Float(getWidth(), 0),
                        520,
                        new float[]{0f, 1f},
                        new Color[]{new Color(80, 30, 180, 30), new Color(0, 0, 0, 0)}
                );
                g2.setPaint(rg);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        main.setOpaque(false);

        // ── Header ────────────────────────────────────────────────────────
        JLabel title = new JLabel("Performance Dashboard");
        title.setForeground(TEXT_PRIMARY);
        title.setFont(FONT_HERO);
        title.setBounds(40, 30, 700, 48);
        main.add(title);

        JLabel sub = new JLabel("Live workout analytics & progress tracking");
        sub.setForeground(TEXT_SECONDARY);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        sub.setBounds(42, 82, 500, 22);
        main.add(sub);

        // thin accent line under header
        JPanel accent = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, VIOLET,
                        200, 0, new Color(80, 30, 160, 0));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        accent.setBounds(42, 110, 220, 2);
        accent.setOpaque(false);
        main.add(accent);

        // ── Stat Cards ────────────────────────────────────────────────────
        Object[][] cards = {
                {"Total Workouts", getWorkoutCount(userId), VIOLET,    "⊛ Logged sessions"},
                {"Calories Burned",getCalories(userId),    EMERALD,   "⊛ kcal estimated"},
                {"Current Weight", getCurrentWeight(userId), AMBER,   "⊛ Last recorded"},
                {"Workout Streak", getStreak(userId),       ROSE,     "⊛ Consecutive days"},
        };
        int cx = 40;
        for (Object[] card : cards) {
            JPanel c = createStatCard(
                    (String) card[0],
                    (String) card[1],
                    (Color)  card[2],
                    (String) card[3]
            );
            c.setBounds(cx, 140, 240, 155);
            main.add(c);
            cx += 262;
        }

        // ── Weight Graph ──────────────────────────────────────────────────
        JPanel linePanel = buildWeightPanel(userId);
        linePanel.setBounds(40, 330, 710, 380);
        main.add(linePanel);

        // ── Donut Chart ───────────────────────────────────────────────────
        JPanel donutPanel = buildDonutPanel(userId);
        donutPanel.setBounds(775, 330, 400, 380);
        main.add(donutPanel);

        return main;
    }

    // ── Stat Card ──────────────────────────────────────────────────────────
    private JPanel createStatCard(String title, String value, Color color, String hint) {
        JPanel card = new JPanel(null) {
            private boolean hovered = false;
            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                });
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color base = hovered ? new Color(26, 28, 52) : CARD_BG;
                g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

                // top accent stripe
                GradientPaint stripe = new GradientPaint(0, 0, color,
                        getWidth(), 0, new Color(color.getRed(), color.getGreen(), color.getBlue(), 0));
                g2.setPaint(stripe);
                g2.fillRoundRect(0, 0, getWidth(), 4, 16, 16);

                // border
                g2.setColor(hovered ? new Color(70, 65, 110) : CARD_BORDER);
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 16, 16);

                // subtle glow dot in top-right
                RadialGradientPaint glow = new RadialGradientPaint(
                        new Point2D.Float(getWidth()-18, 18),
                        30,
                        new float[]{0f, 1f},
                        new Color[]{new Color(color.getRed(), color.getGreen(), color.getBlue(), 40), new Color(0,0,0,0)}
                );
                g2.setPaint(glow);
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.dispose();
            }
        };

        JLabel t = new JLabel(title);
        t.setForeground(TEXT_SECONDARY);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setBounds(20, 22, 200, 18);

        JLabel v = new JLabel(value);
        v.setForeground(color);
        v.setFont(new Font("Segoe UI", Font.BOLD, 34));
        v.setBounds(20, 48, 210, 46);

        JLabel h = new JLabel(hint);
        h.setForeground(TEXT_MUTED);
        h.setFont(FONT_TINY);
        h.setBounds(20, 116, 200, 16);

        // colored indicator dot
        JPanel dot = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(0, 3, 8, 8);
                g2.dispose();
            }
        };
        dot.setOpaque(false);
        dot.setBounds(20, 100, 10, 14);

        card.add(t);
        card.add(v);
        card.add(dot);
        card.add(h);
        return card;
    }

    // ── Weight Line Graph ──────────────────────────────────────────────────
    private JPanel buildWeightPanel(int userId) {
        JPanel wrapper = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.setColor(CARD_BORDER);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 18, 18);
                g2.dispose();
            }
        };
        wrapper.setOpaque(false);

        JLabel hdr = new JLabel("Weight Progress");
        hdr.setForeground(TEXT_PRIMARY);
        hdr.setFont(FONT_TITLE);
        hdr.setBounds(28, 20, 300, 28);
        wrapper.add(hdr);

        JLabel sub = new JLabel("Last 7 entries  ·  kg");
        sub.setForeground(TEXT_MUTED);
        sub.setFont(FONT_TINY);
        sub.setBounds(28, 50, 240, 16);
        wrapper.add(sub);

        // Graph canvas
        JPanel graph = new JPanel() {
            private final int[] weights = {78, 77, 76, 74, 73, 72, 70};
            private final String[] labels = {"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};

            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int padL = 52, padR = 20, padT = 20, padB = 44;
                int w = getWidth() - padL - padR;
                int h = getHeight() - padT - padB;

                int minW = 68, maxW = 80, range = maxW - minW;

                // ── Grid lines ─────────────────────────────────────────
                g2.setStroke(new BasicStroke(1, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                        0, new float[]{4, 6}, 0));
                for (int i = 0; i <= 4; i++) {
                    int gy = padT + (h * i / 4);
                    g2.setColor(new Color(45, 48, 72));
                    g2.drawLine(padL, gy, padL + w, gy);
                    // Y-axis label
                    int weightVal = maxW - (range * i / 4);
                    g2.setStroke(new BasicStroke(1));
                    g2.setColor(TEXT_MUTED);
                    g2.setFont(FONT_TINY);
                    g2.drawString(weightVal + "", 4, gy + 4);
                    g2.setStroke(new BasicStroke(1, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                            0, new float[]{4, 6}, 0));
                }
                g2.setStroke(new BasicStroke(1));

                // Compute point coords
                int n = weights.length;
                int[] px = new int[n];
                int[] py = new int[n];
                for (int i = 0; i < n; i++) {
                    px[i] = padL + (i * w / (n - 1));
                    py[i] = padT + h - ((weights[i] - minW) * h / range);
                }

                // ── Gradient fill under line ────────────────────────────
                GeneralPath fillPath = new GeneralPath();
                fillPath.moveTo(px[0], padT + h);
                fillPath.lineTo(px[0], py[0]);
                for (int i = 1; i < n; i++) {
                    float cx1 = px[i-1] + (px[i] - px[i-1]) / 2f;
                    fillPath.curveTo(cx1, py[i-1], cx1, py[i], px[i], py[i]);
                }
                fillPath.lineTo(px[n-1], padT + h);
                fillPath.closePath();

                GradientPaint fill = new GradientPaint(0, padT, new Color(139, 92, 246, 60),
                        0, padT + h, new Color(139, 92, 246, 0));
                g2.setPaint(fill);
                g2.fill(fillPath);

                // ── Smooth line ─────────────────────────────────────────
                GeneralPath linePath = new GeneralPath();
                linePath.moveTo(px[0], py[0]);
                for (int i = 1; i < n; i++) {
                    float cx1 = px[i-1] + (px[i] - px[i-1]) / 2f;
                    linePath.curveTo(cx1, py[i-1], cx1, py[i], px[i], py[i]);
                }
                g2.setStroke(new BasicStroke(2.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.setColor(VIOLET);
                g2.draw(linePath);

                // ── Data points ─────────────────────────────────────────
                for (int i = 0; i < n; i++) {
                    // outer glow
                    g2.setColor(new Color(139, 92, 246, 50));
                    g2.fillOval(px[i]-9, py[i]-9, 18, 18);
                    // inner dot
                    g2.setColor(CARD_BG);
                    g2.fillOval(px[i]-5, py[i]-5, 10, 10);
                    g2.setColor(VIOLET);
                    g2.setStroke(new BasicStroke(2));
                    g2.drawOval(px[i]-5, py[i]-5, 10, 10);

                    // value tooltip above dot
                    g2.setColor(TEXT_SECONDARY);
                    g2.setFont(FONT_TINY);
                    g2.drawString(weights[i]+"kg", px[i]-10, py[i]-14);

                    // X label
                    g2.setColor(TEXT_MUTED);
                    g2.drawString(labels[i], px[i]-10, padT + h + 22);
                }

                g2.dispose();
            }
        };
        graph.setOpaque(false);
        graph.setBounds(16, 72, 678, 292);
        wrapper.add(graph);

        return wrapper;
    }

    // ── Donut + Legend ────────────────────────────────────────────────────
    private JPanel buildDonutPanel(int userId) {
        JPanel wrapper = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.setColor(CARD_BORDER);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 18, 18);
                g2.dispose();
            }
        };
        wrapper.setOpaque(false);

        JLabel hdr = new JLabel("Workout Mix");
        hdr.setForeground(TEXT_PRIMARY);
        hdr.setFont(FONT_TITLE);
        hdr.setBounds(26, 20, 240, 28);
        wrapper.add(hdr);

        JLabel sub = new JLabel("By category this month");
        sub.setForeground(TEXT_MUTED);
        sub.setFont(FONT_TINY);
        sub.setBounds(26, 50, 200, 16);
        wrapper.add(sub);

        // Donut canvas
        JPanel donut = new JPanel() {
            private final float[][] segments = {
                    {0,   130}, // Strength   ~36%
                    {134, 100}, // Cardio     ~28%
                    {238, 120}, // Flexibility~33%
            };
            private final Color[] colors = {VIOLET, EMERALD, AMBER};
            private final String[] labels = {"Strength","Cardio","Flexibility"};
            private final int[]    pcts   = {36, 28, 36};

            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int size = 180, x = (getWidth()-size)/2, y = 10;
                int cx = x + size/2, cy = y + size/2;

                // track ring (background)
                g2.setColor(new Color(30, 32, 55));
                g2.setStroke(new BasicStroke(26, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
                g2.draw(new Arc2D.Double(x, y, size, size, 0, 360, Arc2D.OPEN));

                // colored arcs with gap
                g2.setStroke(new BasicStroke(26, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                for (int i = 0; i < segments.length; i++) {
                    g2.setColor(colors[i]);
                    g2.draw(new Arc2D.Double(x, y, size, size,
                            segments[i][0] + 2, segments[i][1] - 4, Arc2D.OPEN));
                }

                // center label
                g2.setColor(TEXT_PRIMARY);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 26));
                FontMetrics fm = g2.getFontMetrics();
                String total = "3";
                g2.drawString(total, cx - fm.stringWidth(total)/2, cy + 2);
                g2.setColor(TEXT_MUTED);
                g2.setFont(FONT_TINY);
                fm = g2.getFontMetrics();
                String label2 = "types";
                g2.drawString(label2, cx - fm.stringWidth(label2)/2, cy + 16);

                g2.dispose();
            }
        };
        donut.setOpaque(false);
        donut.setBounds(0, 60, 400, 225);
        wrapper.add(donut);

        // Legend rows
        String[] lnames  = {"Strength","Cardio","Flexibility"};
        Color[]  lcolors = {VIOLET, EMERALD, AMBER};
        int[]    lpct    = {36, 28, 36};
        int ly = 292;
        for (int i = 0; i < lnames.length; i++) {
            JPanel row = buildLegendRow(lnames[i], lcolors[i], lpct[i]);
            row.setBounds(24, ly, 352, 22);
            wrapper.add(row);
            ly += 29;
        }

        return wrapper;
    }

    private JPanel buildLegendRow(String name, Color color, int pct) {
        JPanel row = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // colored dot
                g2.setColor(color);
                g2.fillRoundRect(0, 6, 10, 10, 5, 5);
                // mini progress bar track
                g2.setColor(new Color(35, 37, 60));
                g2.fillRoundRect(130, 8, 160, 6, 3, 3);
                // fill
                int fillW = (int)(160 * pct / 100.0);
                g2.setColor(color);
                g2.fillRoundRect(130, 8, fillW, 6, 3, 3);
                g2.dispose();
            }
        };
        row.setOpaque(false);
        JLabel lbl = new JLabel(name);
        lbl.setForeground(TEXT_SECONDARY);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setBounds(18, 2, 100, 18);
        JLabel pctLbl = new JLabel(pct + "%");
        pctLbl.setForeground(color);
        pctLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        pctLbl.setBounds(300, 2, 40, 18);
        row.add(lbl);
        row.add(pctLbl);
        return row;
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  DATABASE HELPERS  (unchanged logic)
    // ═══════════════════════════════════════════════════════════════════════
    private String getWorkoutCount(int userId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT COUNT(*) FROM workouts WHERE user_id=?");
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return String.valueOf(rs.getInt(1));
        } catch (Exception e) { e.printStackTrace(); }
        return "0";
    }

    private String getCalories(int userId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT SUM(duration * 8) FROM workouts WHERE user_id=?");
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return String.valueOf(rs.getInt(1));
        } catch (Exception e) { e.printStackTrace(); }
        return "0";
    }

    private String getCurrentWeight(int userId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT weight FROM progress WHERE user_id=? ORDER BY id DESC LIMIT 1");
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return rs.getDouble("weight") + " kg";
        } catch (Exception e) { e.printStackTrace(); }
        return "— kg";
    }

    private String getStreak(int userId) {
        return "7 Days";
    }
}
