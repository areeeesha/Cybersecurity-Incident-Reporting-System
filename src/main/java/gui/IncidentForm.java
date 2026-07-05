package gui;

import database.MongoDBConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.time.LocalDateTime;

public class IncidentForm extends JFrame {

    private JTextField titleField;
    private JComboBox<String> categoryField;
    private JComboBox<String> severityBox;
    private JComboBox<String> priorityBox;
    private JTextField systemField;
    private JTextArea descriptionArea;
    private JTextField reportedByField;
    private JTextField assignedToField;
    private JSpinner damageSpinner;
    private JButton submitButton;
    private JButton clearButton;
    private JButton backButton;

    // Professional UI Colors (Modern Flat Palette)
    private final Color COLOR_BG = new Color(249, 250, 251);       
    private final Color COLOR_CARD = Color.WHITE;                  
    private final Color COLOR_PRIMARY = new Color(31, 41, 55);     
    private final Color COLOR_SECONDARY = new Color(229, 231, 235); 
    private final Color COLOR_TEXT_MAIN = new Color(17, 24, 39);   
    private final Color COLOR_TEXT_MUTED = new Color(107, 114, 128); 

    public IncidentForm() {
        setTitle("Report New Cybersecurity Incident");
        setSize(750, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(COLOR_BG);

        setLayout(new BorderLayout());

        // --- Header Panel ---
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 45, 25));
        headerPanel.setBackground(COLOR_BG);
        JLabel heading = new JLabel("New Incident Report");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(COLOR_TEXT_MAIN);
        headerPanel.add(heading);
        add(headerPanel, BorderLayout.NORTH);

        // --- Central Form Card ---
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(COLOR_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_SECONDARY, 1, true),
                new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        // Row 0: Title
        addFormLabel(cardPanel, "Incident Title", labelFont, gbc, 0, 0);
        titleField = createStyledTextField(fieldFont);
        gbc.gridx = 1; gbc.weightx = 1.0;
        cardPanel.add(titleField, gbc);

        // Row 1: Category
        addFormLabel(cardPanel, "Category", labelFont, gbc, 0, 1);
        String[] categories = {"Malware", "Phishing", "DDoS Attack", "Unauthorized Access", "Data Breach", "Ransomware", "Social Engineering", "Other"};
        categoryField = createStyledComboBox(categories, fieldFont);
        gbc.gridx = 1;
        cardPanel.add(categoryField, gbc);

        // Row 2: Severity
        addFormLabel(cardPanel, "Severity", labelFont, gbc, 0, 2);
        String[] severities = {"Low", "Medium", "High", "Critical"};
        severityBox = createStyledComboBox(severities, fieldFont);
        gbc.gridx = 1;
        cardPanel.add(severityBox, gbc);

        // Row 3: Priority
        addFormLabel(cardPanel, "Priority", labelFont, gbc, 0, 3);
        String[] priorities = {"Low", "Medium", "High", "Urgent"};
        priorityBox = createStyledComboBox(priorities, fieldFont);
        gbc.gridx = 1;
        cardPanel.add(priorityBox, gbc);

        // Row 4: Affected System
        addFormLabel(cardPanel, "Affected System", labelFont, gbc, 0, 4);
        systemField = createStyledTextField(fieldFont);
        gbc.gridx = 1;
        cardPanel.add(systemField, gbc);

        // Row 5: Reported By
        addFormLabel(cardPanel, "Reported By", labelFont, gbc, 0, 5);
        reportedByField = createStyledTextField(fieldFont);
        gbc.gridx = 1;
        cardPanel.add(reportedByField, gbc);

        // Row 6: Assigned To
        addFormLabel(cardPanel, "Assigned To", labelFont, gbc, 0, 6);
        assignedToField = createStyledTextField(fieldFont);
        gbc.gridx = 1;
        cardPanel.add(assignedToField, gbc);

        // Row 7: Estimated Damage (Pakistani Rupees PKR Format)
        addFormLabel(cardPanel, "Estimated Damage (Rs.)", labelFont, gbc, 0, 7);
        damageSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 50000000, 5000)); // Max limit bumped up for standard PKR scales
        damageSpinner.setFont(fieldFont);
        damageSpinner.setPreferredSize(new Dimension(25, 35)); 
        damageSpinner.setBorder(BorderFactory.createLineBorder(COLOR_SECONDARY, 1));
        
        JComponent editor = damageSpinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField spinnerField = ((JSpinner.DefaultEditor) editor).getTextField();
            spinnerField.setBackground(Color.WHITE);
            spinnerField.setForeground(COLOR_TEXT_MAIN);
            spinnerField.setBorder(new EmptyBorder(0, 5, 0, 5));
        }
        gbc.gridx = 1; gbc.weightx = 1.0;
        cardPanel.add(damageSpinner, gbc); 

        // Row 8: Description (Isolated Clean Multiline Area)
        addFormLabel(cardPanel, "Description", labelFont, gbc, 0, 8);
        descriptionArea = new JTextArea(6, 25); 
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(fieldFont);
        descriptionArea.setForeground(COLOR_TEXT_MAIN);
        descriptionArea.setBorder(new EmptyBorder(8, 10, 8, 10));
        
        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setBorder(BorderFactory.createLineBorder(COLOR_SECONDARY));
        gbc.gridx = 1; gbc.weightx = 1.0;
        cardPanel.add(descriptionScroll, gbc);

        // Frame Layout Spacing Wrapper
        JPanel marginWrapper = new JPanel(new BorderLayout());
        marginWrapper.setBackground(COLOR_BG);
        marginWrapper.setBorder(new EmptyBorder(0, 45, 15, 45));
        marginWrapper.add(cardPanel, BorderLayout.CENTER);
        add(marginWrapper, BorderLayout.CENTER);

        // --- Action Buttons Footer ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        footerPanel.setBackground(COLOR_BG);
        footerPanel.setBorder(new EmptyBorder(0, 45, 20, 45));

        backButton = createStyledButton("Back", false);
        clearButton = createStyledButton("Clear Form", false);
        submitButton = createStyledButton("Submit Incident", true);

        submitButton.addActionListener(e -> saveIncident());
        clearButton.addActionListener(e -> clearForm());
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        footerPanel.add(backButton);
        footerPanel.add(clearButton);
        footerPanel.add(submitButton);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addFormLabel(JPanel panel, String text, Font font, GridBagConstraints gbc, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(COLOR_TEXT_MUTED);
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.weightx = 0.0;
        panel.add(label, gbc);
    }

    private JTextField createStyledTextField(Font font) {
        JTextField tf = new JTextField(25);
        tf.setFont(font);
        tf.setPreferredSize(new Dimension(25, 35));
        tf.setForeground(COLOR_TEXT_MAIN);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_SECONDARY, 1, true),
                new EmptyBorder(0, 10, 0, 10)
        ));
        return tf;
    }

    private JComboBox<String> createStyledComboBox(String[] items, Font font) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(font);
        cb.setPreferredSize(new Dimension(cb.getPreferredSize().width, 35));
        cb.setBackground(Color.WHITE);
        cb.setForeground(COLOR_TEXT_MAIN);
        cb.setBorder(new LineBorder(COLOR_SECONDARY, 1, true));
        return cb;
    }

    private JButton createStyledButton(String text, boolean isPrimary) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (isPrimary) {
            button.setBackground(COLOR_PRIMARY);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder());
        } else {
            button.setBackground(Color.WHITE);
            button.setForeground(COLOR_PRIMARY);
            button.setBorder(new LineBorder(COLOR_SECONDARY, 1, true));
        }
        return button;
    }

    private boolean validateForm() {
        if (titleField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter incident title.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (systemField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter affected system.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (descriptionArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter description.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void saveIncident() {
        if (!validateForm()) return;

        try {
            MongoDatabase db = MongoDBConnection.connect();
            MongoCollection<Document> collection = db.getCollection("incidents");

            Document incident = new Document()
                    .append("title", titleField.getText().trim())
                    .append("category", categoryField.getSelectedItem())
                    .append("severity", severityBox.getSelectedItem())
                    .append("priority", priorityBox.getSelectedItem())
                    .append("status", "Open")
                    .append("affectedSystem", systemField.getText().trim())
                    .append("description", descriptionArea.getText().trim())
                    .append("reportedBy", reportedByField.getText().trim())
                    .append("assignedTo", assignedToField.getText().trim())
                    .append("createdDate", LocalDateTime.now().toString())
                    .append("resolvedDate", null)
                    .append("estimatedDamage", damageSpinner.getValue());

            collection.insertOne(incident);
            JOptionPane.showMessageDialog(this, "Incident submitted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving incident:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        titleField.setText("");
        categoryField.setSelectedIndex(0);
        severityBox.setSelectedIndex(0);
        priorityBox.setSelectedIndex(0);
        systemField.setText("");
        descriptionArea.setText("");
        reportedByField.setText("");
        assignedToField.setText("");
        damageSpinner.setValue(0);
    }
}