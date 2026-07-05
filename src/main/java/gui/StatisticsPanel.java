package gui;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoDBConnection;
import org.bson.Document;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class StatisticsPanel extends JFrame {

    private MongoCollection<Document> collection;

    // Matching UI Design Palette
    private final Color COLOR_BG = new Color(249, 250, 251);       // Clean light background
    private final Color COLOR_CARD = Color.WHITE;                  // Crisp white containers
    private final Color COLOR_PRIMARY = new Color(31, 41, 55);     // Premium dark slate gray
    private final Color COLOR_SECONDARY = new Color(229, 231, 235); // Subtle border line color
    private final Color COLOR_TEXT_MAIN = new Color(17, 24, 39);   // Clear off-black text
    private final Color COLOR_TEXT_MUTED = new Color(107, 114, 128); // Muted functional text

    public StatisticsPanel() throws Exception {
        setTitle("Incident Statistics Dashboard");
        setSize(1050, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(COLOR_BG);

        // Connect Database
        MongoDatabase db = MongoDBConnection.connect();
        collection = db.getCollection("incidents");

        // Main Wrapper Layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(COLOR_BG);

        // --- Header Panel ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_PRIMARY);
        headerPanel.setBorder(new EmptyBorder(20, 35, 20, 35));

        JLabel title = new JLabel("Cybersecurity Incident Analytics");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerPanel.add(title, BorderLayout.WEST);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });
        headerPanel.add(backButton, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // --- Content Frame Panel ---
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(COLOR_BG);
        contentPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        // --- Top Row metrics Row Layout ---
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        cardsPanel.setBackground(COLOR_BG);

        long totalIncidents = collection.countDocuments();
        long criticalIncidents = collection.countDocuments(new Document("severity", "Critical"));
        long resolvedIncidents = collection.countDocuments(new Document("status", "Resolved"));
        long openIncidents = collection.countDocuments(new Document("status", "Open"));

        cardsPanel.add(createStatCard("Total Incidents", String.valueOf(totalIncidents)));
        cardsPanel.add(createStatCard("Critical Status", String.valueOf(criticalIncidents)));
        cardsPanel.add(createStatCard("Resolved Cases", String.valueOf(resolvedIncidents)));
        cardsPanel.add(createStatCard("Open Tasks", String.valueOf(openIncidents)));
        
        // Lock max heights on metrics blocks to maintain grid proportionality
        cardsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        contentPanel.add(cardsPanel);

        contentPanel.add(Box.createVerticalStrut(25));

        // --- Center Metrics Row Layout ---
        JPanel analyticsPanel = new JPanel(new GridLayout(1, 2, 25, 0));
        analyticsPanel.setBackground(COLOR_BG);

        // Group 1: Severity List Check
        JPanel severityPanel = createAnalyticsPanel("Incidents by Severity");
        severityPanel.add(createStatLabel("Low Level:   " + collection.countDocuments(new Document("severity", "Low"))));
        severityPanel.add(createStatLabel("Medium Level:   " + collection.countDocuments(new Document("severity", "Medium"))));
        severityPanel.add(createStatLabel("High Level:   " + collection.countDocuments(new Document("severity", "High"))));
        severityPanel.add(createStatLabel("Critical Level:   " + collection.countDocuments(new Document("severity", "Critical"))));
        analyticsPanel.add(severityPanel);

        // Group 2: Categories List Check
        JPanel categoryPanel = createAnalyticsPanel("Incidents by Category");
        String[] categories = {"Malware", "Phishing", "DDoS Attack", "Unauthorized Access", "Data Breach", "Ransomware", "Social Engineering", "Other"};
        for (String category : categories) {
            long count = collection.countDocuments(new Document("category", category));
            categoryPanel.add(createStatLabel(category + ":   " + count));
        }
        analyticsPanel.add(categoryPanel);
        
        analyticsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
        contentPanel.add(analyticsPanel);

        contentPanel.add(Box.createVerticalStrut(25));

        // --- Financial Losses Block (Pakistani Rupees Format) ---
        JPanel damagePanel = createAnalyticsPanel("Total Estimated Financial Impact");
        damagePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 5));

        long totalDamage = 0;
        for (Document doc : collection.find()) {
            Object value = doc.get("estimatedDamage");
            if (value instanceof Number) { // Safe checking for any numeric format type safely
                totalDamage += ((Number) value).longValue();
            }
        }

        JLabel damageLabel = new JLabel("Rs. " + String.format("%,d", totalDamage));
        damageLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        damageLabel.setForeground(new Color(220, 38, 38)); // Accent deep red alert highlighting impact
        damagePanel.add(damageLabel);
        
        damagePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));
        contentPanel.add(damagePanel);

        // Inner viewport styling adjustments
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    // --- Helper Component Building Blocks ---

    private JPanel createStatCard(String title, String value) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_SECONDARY, 1, true),
                new EmptyBorder(15, 20, 15, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(COLOR_TEXT_MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(COLOR_TEXT_MAIN);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(valueLabel);

        return panel;
    }

    private JPanel createAnalyticsPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_SECONDARY, 1, true),
                new EmptyBorder(20, 25, 20, 25)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(COLOR_TEXT_MAIN);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(12));

        return panel;
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(COLOR_TEXT_MAIN);
        label.setBorder(new EmptyBorder(4, 0, 4, 0));
        return label;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(100, 36));
        button.setBackground(new Color(55, 65, 81)); // Clean mid-slate shade
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
}