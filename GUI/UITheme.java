import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class UITheme {

    public static final Color BACKGROUND = new Color(18, 24, 48);
    public static final Color CARD = new Color(30, 39, 72);
    public static final Color PURPLE = new Color(124, 92, 255);
    public static final Color TEXT = new Color(240, 243, 255);
    public static final Color MUTED = new Color(185, 193, 220);

    public static JPanel page() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));
        return panel;
    }

    public static JLabel title(String value) {
        JLabel label = new JLabel(value);
        label.setForeground(TEXT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 25));
        return label;
    }

    public static JLabel subtitle(String value) {
        JLabel label = new JLabel(value);
        label.setForeground(MUTED);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return label;
    }

    public static JButton button(String value) {
        JButton button = new JButton(value);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(PURPLE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 18, 11, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static JPanel card() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD);
        panel.setBorder(new EmptyBorder(22, 24, 22, 24));
        return panel;
    }

    public static void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setForeground(new Color(35, 42, 65));
        table.setSelectionBackground(new Color(220, 213, 255));
        table.setGridColor(new Color(225, 228, 238));
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(PURPLE);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 34));
    }

    public static void prepare(JFrame frame, String title,
                               int width, int height) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(width, height));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}