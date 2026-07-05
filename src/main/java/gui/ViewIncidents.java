package gui;

import database.MongoDBConnection;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ViewIncidents extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton deleteButton;
    private JButton updateButton;
    private JButton editButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JButton backButton;

    private JComboBox<String> statusBox;
    private JComboBox<String> filterBox;

    private JTextField searchField;

    Font mainFont = new Font("Segoe UI", Font.PLAIN, 12);

    public ViewIncidents() {

        setTitle("Manage Cybersecurity Incidents");
        setSize(1250, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // TOP PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createTitledBorder("Search & Filter"));

        topPanel.add(new JLabel("Search:"));
        searchField = new JTextField(18);
        searchField.setFont(mainFont);
        topPanel.add(searchField);

        searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchIncidents());
        topPanel.add(searchButton);

        topPanel.add(new JLabel("Status:"));

        filterBox = new JComboBox<>(new String[]{"All", "Open", "Investigating", "Resolved"});
        filterBox.addActionListener(e -> loadIncidents());
        topPanel.add(filterBox);

        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadIncidents());
        topPanel.add(refreshButton);

        add(topPanel, BorderLayout.NORTH);

        // TABLE
        String[] columns = {
                "ObjectId", "ID", "Title", "Category", "Severity",
                "Priority", "Status", "Affected System",
                "Reported By", "Assigned To", "Created Date"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model) {

            public Component prepareRenderer(javax.swing.table.TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                }
                return c;
            }
        };

        table.setFont(mainFont);
        table.setRowHeight(28);
        table.setSelectionBackground(new Color(40, 40, 40));
        table.setSelectionForeground(Color.WHITE);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(230, 230, 230));

        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.DARK_GRAY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);

        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(140);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(6).setPreferredWidth(120);
        table.getColumnModel().getColumn(7).setPreferredWidth(160);
        table.getColumnModel().getColumn(8).setPreferredWidth(150);
        table.getColumnModel().getColumn(9).setPreferredWidth(150);
        table.getColumnModel().getColumn(10).setPreferredWidth(180);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        statusBox = new JComboBox<>(new String[]{"Open", "Investigating", "Resolved"});
        bottomPanel.add(statusBox);

        updateButton = new JButton("Update Status");
        updateButton.addActionListener(e -> updateIncidentStatus());
        bottomPanel.add(updateButton);

        editButton = new JButton("Edit");
        editButton.addActionListener(e -> editIncident());
        bottomPanel.add(editButton);

        deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteIncident());
        bottomPanel.add(deleteButton);

        backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            new Dashboard();
        });
        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadIncidents();

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                new Dashboard();
            }
        });

        setVisible(true);
    }

    // LOAD
    private void loadIncidents() {

        model.setRowCount(0);

        try {
            MongoDatabase db = MongoDBConnection.connect();
            MongoCollection<Document> collection = db.getCollection("incidents");

            FindIterable<Document> incidents;

            String filter = (String) filterBox.getSelectedItem();

            if ("All".equals(filter)) {
                incidents = collection.find();
            } else {
                incidents = collection.find(Filters.eq("status", filter));
            }

            for (Document doc : incidents) {

                String id = doc.getObjectId("_id").toString();

                model.addRow(new Object[]{
                        id,
                        id.substring(0, 8),
                        doc.getString("title"),
                        doc.getString("category"),
                        doc.getString("severity"),
                        doc.getString("priority"),
                        doc.getString("status"),
                        doc.getString("affectedSystem"),
                        doc.getString("reportedBy"),
                        doc.getString("assignedTo"),
                        doc.getString("createdDate")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // SEARCH
    private void searchIncidents() {

        String key = searchField.getText().trim();

        if (key.isEmpty()) return;

        model.setRowCount(0);

        try {
            MongoDatabase db = MongoDBConnection.connect();
            MongoCollection<Document> collection = db.getCollection("incidents");

            FindIterable<Document> incidents = collection.find(
                    Filters.or(
                            Filters.regex("title", key, "i"),
                            Filters.regex("category", key, "i"),
                            Filters.regex("affectedSystem", key, "i")
                    )
            );

            for (Document doc : incidents) {

                String id = doc.getObjectId("_id").toString();

                model.addRow(new Object[]{
                        id,
                        id.substring(0, 8),
                        doc.getString("title"),
                        doc.getString("category"),
                        doc.getString("severity"),
                        doc.getString("priority"),
                        doc.getString("status"),
                        doc.getString("affectedSystem"),
                        doc.getString("reportedBy"),
                        doc.getString("assignedTo"),
                        doc.getString("createdDate")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // DELETE
    private void deleteIncident() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        row = table.convertRowIndexToModel(row);

        String id = model.getValueAt(row, 0).toString();

        try {
            MongoDatabase db = MongoDBConnection.connect();
            db.getCollection("incidents")
                    .deleteOne(Filters.eq("_id", new ObjectId(id)));

            model.removeRow(row);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // UPDATE
    private void updateIncidentStatus() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        row = table.convertRowIndexToModel(row);

        String id = model.getValueAt(row, 0).toString();
        String status = statusBox.getSelectedItem().toString();

        try {
            MongoDatabase db = MongoDBConnection.connect();

            db.getCollection("incidents").updateOne(
                    Filters.eq("_id", new ObjectId(id)),
                    new Document("$set", new Document("status", status))
            );

            model.setValueAt(status, row, 6);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // EDIT (kept clean, no popup clutter)
    private void editIncident() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        row = table.convertRowIndexToModel(row);

        String id = model.getValueAt(row, 0).toString();

        new EditIncidentDialog(this, id);
    }

    public void refreshTable() {
        loadIncidents();
    }
}