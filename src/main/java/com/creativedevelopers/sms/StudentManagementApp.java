package com.creativedevelopers.sms;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class StudentManagementApp extends JFrame {

    private StudentDAO dao = new StudentDAO();
    private StudentTableModel tableModel = new StudentTableModel();
    private JTable table = new JTable(tableModel);
    private JTextField searchField = new JTextField(20);
    private JButton addBtn = new JButton("Add");
    private JButton editBtn = new JButton("Edit");
    private JButton deleteBtn = new JButton("Delete");
    private JButton refreshBtn = new JButton("Refresh");

    public StudentManagementApp() {
        super("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 520);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new BorderLayout(10,10));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.add(new JLabel("Search:"));
        left.add(searchField);
        top.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        right.add(addBtn);
        right.add(editBtn);
        right.add(deleteBtn);
        right.add(refreshBtn);
        top.add(right, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Listeners
        addBtn.addActionListener(e -> onAdd());
        editBtn.addActionListener(e -> onEdit());
        deleteBtn.addActionListener(e -> onDelete());
        refreshBtn.addActionListener(e -> loadAll());

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { onSearch(); }
            public void removeUpdate(DocumentEvent e) { onSearch(); }
            public void changedUpdate(DocumentEvent e) { onSearch(); }
        });

        loadAll();
    }

    private void onSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) {
            loadAll();
            return;
        }
        try {
            List<Student> list = dao.search(q);
            tableModel.setData(list);
        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void loadAll() {
        try {
            tableModel.setData(dao.findAll());
        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void onAdd() {
        StudentFormDialog dlg = new StudentFormDialog(this, null);
        dlg.setVisible(true);
        if (dlg.isSaved()) {
            try {
                dao.insert(dlg.toStudent(null));
                loadAll();
            } catch (SQLException ex) {
                showError(ex);
            }
        }
    }

    private void onEdit() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a student to edit.");
            return;
        }
        Student s = tableModel.getStudentAt(row);
        StudentFormDialog dlg = new StudentFormDialog(this, s);
        dlg.setVisible(true);
        if (dlg.isSaved()) {
            Student updated = dlg.toStudent(s.getId());
            try {
                dao.update(updated);
                loadAll();
            } catch (SQLException ex) {
                showError(ex);
            }
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a student to delete.");
            return;
        }
        Student s = tableModel.getStudentAt(row);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete student \"" + s.getName() + "\" (ID " + s.getId() + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.deleteById(s.getId());
                loadAll();
            } catch (SQLException ex) {
                showError(ex);
            }
        }
    }

    private void showError(Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementApp().setVisible(true));
    }
}
