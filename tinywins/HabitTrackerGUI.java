package tinywins;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class HabitTrackerGUI extends JFrame {

    private static final Color BACKGROUND = new Color(0xE3DED4);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT = new Color(0x1F2937);
    private static final Color MUTED = new Color(0x6B7280);
    private static final Color HEADER_TEXT = new Color(0x1F2937);
    private static final Color HEADER_MUTED = new Color(0x4B5563);
    private static final Color LINE = new Color(0xE5E7EB);
    private static final Color FIELD_LINE = new Color(0xD1D5DB);
    private static final Color TOTAL_CARD = new Color(0xCBD5E1);
    private static final Color DONE_CARD = new Color(0xBBF0D2);
    private static final Color PENDING_CARD = new Color(0xFCE7A6);
    private static final Color DONE_TEXT = new Color(0x166534);
    private static final Color PENDING_TEXT = new Color(0x92400E);
    private static final Color ADD_COLOR = new Color(0x334155);
    private static final Color DONE_COLOR = new Color(0x0F766E);
    private static final Color DELETE_COLOR = new Color(0xB91C1C);

    private static final String FONT = "Segoe UI";

    private HabitManager manager = new HabitManager();
    private DefaultListModel<Habit> listModel = new DefaultListModel<>();
    private JList<Habit> habitList = new JList<>(listModel);
    private JTextField habitField = new JTextField();
    private JLabel totalLabel = new JLabel();
    private JLabel completedLabel = new JLabel();
    private JLabel pendingLabel = new JLabel();
    private JLabel messageLabel = new JLabel("", JLabel.CENTER);
    private JLabel rankLabel = new JLabel("", JLabel.CENTER);
    private JProgressBar rankBar = new JProgressBar(0, 100);
    private Random random = new Random();
    private String[] cheers = {
            "Nice one! Tiny win unlocked.",
            "Look at you go!",
            "One small step, one big smile.",
            "That's how habits bloom.",
            "Keep it up, you're growing."
    };

    public HabitTrackerGUI() {
        setTitle("Tiny Wins");
        setSize(600, 770);
        setMinimumSize(new Dimension(520, 670));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        add(buildTopPanel(), BorderLayout.NORTH);
        add(buildCenterPanel(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        refresh();
    }

    private JPanel buildTopPanel() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BACKGROUND);
        top.add(buildHeader(), BorderLayout.NORTH);
        top.add(buildStatsPanel(), BorderLayout.CENTER);

        messageLabel.setFont(new Font(FONT, Font.BOLD, 15));
        messageLabel.setForeground(DONE_COLOR);

        rankLabel.setFont(new Font(FONT, Font.BOLD, 15));
        rankLabel.setForeground(TEXT);

        rankBar.setPreferredSize(new Dimension(100, 12));
        rankBar.setForeground(DONE_COLOR);
        rankBar.setBackground(Color.WHITE);
        rankBar.setBorderPainted(false);

        JPanel barWrap = new JPanel(new BorderLayout());
        barWrap.setBackground(BACKGROUND);
        barWrap.setBorder(BorderFactory.createEmptyBorder(4, 60, 4, 60));
        barWrap.add(rankBar, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(3, 1, 0, 2));
        bottom.setBackground(BACKGROUND);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        bottom.add(rankLabel);
        bottom.add(barWrap);
        bottom.add(messageLabel);
        top.add(bottom, BorderLayout.SOUTH);
        return top;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new GridLayout(3, 1, 0, 2));
        header.setBackground(BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(26, 20, 14, 20));

        JLabel title = new JLabel("<html>tiny wins<font color='#0F766E'>.</font></html>", JLabel.CENTER);
        title.setFont(new Font(FONT, Font.BOLD, 42));
        title.setForeground(HEADER_TEXT);

        JLabel heading = new JLabel("Grow at your own pace", JLabel.CENTER);
        heading.setFont(new Font(FONT, Font.PLAIN, 18));
        heading.setForeground(HEADER_TEXT);

        JLabel support = new JLabel("A little progress, one habit at a time", JLabel.CENTER);
        support.setFont(new Font(FONT, Font.PLAIN, 14));
        support.setForeground(HEADER_MUTED);

        header.add(title);
        header.add(heading);
        header.add(support);
        return header;
    }

    private JPanel buildStatsPanel() {
        JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
        stats.setBackground(BACKGROUND);
        stats.setBorder(BorderFactory.createEmptyBorder(0, 20, 14, 20));
        stats.add(createCard("Total Habits", totalLabel, TOTAL_CARD, TEXT));
        stats.add(createCard("Completed", completedLabel, DONE_CARD, DONE_TEXT));
        stats.add(createCard("Pending", pendingLabel, PENDING_CARD, PENDING_TEXT));
        return stats;
    }

    private JPanel createCard(String title, JLabel valueLabel, Color color, Color numberColor) {
        RoundedPanel card = new RoundedPanel(new GridLayout(2, 1), color);
        card.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font(FONT, Font.PLAIN, 14));
        titleLabel.setForeground(MUTED);

        valueLabel.setFont(new Font(FONT, Font.BOLD, 34));
        valueLabel.setForeground(numberColor);

        card.add(titleLabel);
        card.add(valueLabel);
        return card;
    }

    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(BACKGROUND);
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 6, 20));

        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 12), CARD_BG);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel heading = new JLabel("Today's little goals");
        heading.setFont(new Font(FONT, Font.BOLD, 20));
        heading.setForeground(TEXT);

        RoundedButton addButton = new RoundedButton("Add Habit", ADD_COLOR);
        addButton.addActionListener(e -> addHabit());

        habitField.setFont(new Font(FONT, Font.PLAIN, 15));
        habitField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_LINE),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        JPanel inputRow = new JPanel(new BorderLayout(10, 0));
        inputRow.setOpaque(false);
        inputRow.add(habitField, BorderLayout.CENTER);
        inputRow.add(addButton, BorderLayout.EAST);

        JPanel topPart = new JPanel(new BorderLayout(0, 10));
        topPart.setOpaque(false);
        topPart.add(heading, BorderLayout.NORTH);
        topPart.add(inputRow, BorderLayout.CENTER);

        habitList.setFont(new Font(FONT, Font.PLAIN, 16));
        habitList.setSelectionBackground(new Color(0xCBD5E1));
        habitList.setSelectionForeground(TEXT);
        habitList.setCellRenderer(new HabitRenderer());

        JScrollPane scrollPane = new JScrollPane(habitList);
        scrollPane.setBorder(BorderFactory.createLineBorder(LINE));

        RoundedButton completeButton = new RoundedButton("Mark Completed", DONE_COLOR);
        completeButton.addActionListener(e -> completeSelectedHabit());

        RoundedButton deleteButton = new RoundedButton("Delete Habit", DELETE_COLOR);
        deleteButton.addActionListener(e -> deleteSelectedHabit());

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        buttonRow.setOpaque(false);
        buttonRow.add(completeButton);
        buttonRow.add(deleteButton);

        card.add(topPart, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(buttonRow, BorderLayout.SOUTH);

        center.add(card, BorderLayout.CENTER);
        return center;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel();
        footer.setBackground(BACKGROUND);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 14, 0));

        JLabel label = new JLabel("Celebrate your tiny wins.");
        label.setFont(new Font(FONT, Font.ITALIC, 14));
        label.setForeground(HEADER_MUTED);

        footer.add(label);
        return footer;
    }

    private void addHabit() {
        String name = habitField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a habit name.");
            return;
        }
        manager.addHabit(name);
        habitField.setText("");
        refresh();
    }

    private void completeSelectedHabit() {
        int index = habitList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a habit first.");
            return;
        }
        int oldRank = manager.getRankIndex();
        boolean done = manager.completeHabit(index);
        if (!done) {
            JOptionPane.showMessageDialog(this, "This habit is already completed.");
        }
        refresh();
        habitList.setSelectedIndex(index);
        if (done) {
            if (manager.getRankIndex() > oldRank) {
                messageLabel.setText("RANK UP! You're now " + manager.getRankName() + "!");
            } else if (manager.getPendingCount() > 0) {
                messageLabel.setText("+" + manager.getLastXpGained() + " XP. "
                        + cheers[random.nextInt(cheers.length)]);
            } else {
                messageLabel.setText("All done! +" + manager.getLastXpGained()
                        + " XP (includes +" + HabitManager.ALL_DONE_BONUS + " bonus)");
            }
        }
    }

    private void deleteSelectedHabit() {
        int index = habitList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select a habit first.");
            return;
        }
        manager.deleteHabit(index);
        refresh();
    }

    private void refresh() {
        listModel.clear();
        for (Habit habit : manager.getHabits()) {
            listModel.addElement(habit);
        }
        totalLabel.setText(String.valueOf(manager.getTotalCount()));
        completedLabel.setText(String.valueOf(manager.getCompletedCount()));
        pendingLabel.setText(String.valueOf(manager.getPendingCount()));
        messageLabel.setText(getStatusMessage());
        rankLabel.setText(getRankText());
        rankBar.setValue(manager.getRankProgressPercent());
    }

    private String getStatusMessage() {
        if (manager.getTotalCount() == 0) {
            return "Add your first tiny goal to begin.";
        }
        if (manager.getPendingCount() == 0) {
            return "All done today. You bloomed!";
        }
        return manager.getPendingCount() + " to go. You've got this.";
    }

    private String getRankText() {
        String text = "Rank: " + manager.getRankName() + "  \u2022  " + manager.getXp() + " XP";
        if (!manager.isMaxRank()) {
            text += "  \u2022  " + manager.getXpToNextRank() + " XP to next rank";
        }
        return text;
    }

    // Decides how each row of the list looks (green with a tick for completed).
    private class HabitRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            Habit habit = (Habit) value;
            setText(habit.getName());
            setIcon(new StatusIcon(habit.isCompleted()));
            setIconTextGap(12);
            if (habit.isCompleted()) {
                if (!isSelected) {
                    setBackground(DONE_CARD);
                    setForeground(DONE_TEXT);
                }
            } else {
                if (!isSelected) {
                    setBackground(CARD_BG);
                    setForeground(TEXT);
                }
            }
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, LINE),
                    BorderFactory.createEmptyBorder(11, 12, 11, 12)));
            return this;
        }
    }

    // Draws the circle (pending) or the green circle with a tick (completed).
    private static class StatusIcon implements Icon {
        private static final int SIZE = 20;
        private boolean done;

        StatusIcon(boolean done) {
            this.done = done;
        }

        @Override
        public int getIconWidth() {
            return SIZE;
        }

        @Override
        public int getIconHeight() {
            return SIZE;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (done) {
                g2.setColor(DONE_COLOR);
                g2.fillOval(x, y, SIZE, SIZE);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawPolyline(
                        new int[] { x + 5, x + 9, x + 15 },
                        new int[] { y + 10, y + 14, y + 6 },
                        3);
            } else {
                g2.setColor(MUTED);
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(x + 1, y + 1, SIZE - 2, SIZE - 2);
            }
            g2.dispose();
        }
    }

    // A panel that paints itself with rounded corners.
    private static class RoundedPanel extends JPanel {
        private Color fill;

        RoundedPanel(LayoutManager layout, Color fill) {
            super(layout);
            this.fill = fill;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // A button that paints itself with rounded corners.
    private static class RoundedButton extends JButton {
        private Color fill;

        RoundedButton(String text, Color fill) {
            super(text);
            this.fill = fill;
            setFont(new Font(FONT, Font.BOLD, 14));
            setForeground(Color.WHITE);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isPressed() ? fill.darker() : fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}