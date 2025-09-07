package com.creativedevelopers.sms;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class StudentFormDialog extends JDialog {
    private JTextField nameField = new JTextField(20);
    private JTextField emailField = new JTextField(20);
    private JTextField courseField = new JTextField(20);
    private JTextField dobField = new JTextField(10); // yyyy-MM-dd

    private boolean saved = false;

    public StudentFormDialog(Window parent, Student existing) {
        super(parent, "Student Details", ModalityType.APPLICATION_MODAL);
        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5,5,5,5);
        gc.anchor = GridBagConstraints.WEST;
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0; gc.gridy = 0;
        form.add(new JLabel("Name:"), gc);
        gc.gridx = 1;
        form.add(nameField, gc);

        gc.gridx = 0; gc.gridy++;
        form.add(new JLabel("Email:"), gc);
        gc.gridx = 1;
        form.add(emailField, gc);

        gc.gridx = 0; gc.gridy++;
        form.add(new JLabel("Course:"), gc);
        gc.gridx = 1;
        form.add(courseField, gc);

        gc.gridx = 0; gc.gridy++;
        form.add(new JLabel("Date of Birth (yyyy-MM-dd):"), gc);
        gc.gridx = 1;
        form.add(dobField, gc);

        if (existing != null) {
            nameField.setText(existing.getName());
            emailField.setText(existing.getEmail());
            courseField.setText(existing.getCourse());
            dobField.setText(existing.getDob().toString());
        }

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");
        actions.add(btnSave);
        actions.add(btnCancel);

        add(form, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> {
            if (validateInputs()) {
                saved = true;
                setVisible(false);
            }
        });
        btnCancel.addActionListener(e -> setVisible(false));

        pack();
        setLocationRelativeTo(parent);
    }

    private boolean validateInputs() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String course = courseField.getText().trim();
        String dob = dobField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty() || dob.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required", "Validation", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            LocalDate.parse(dob);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "DOB must be in yyyy-MM-dd format", "Validation", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public boolean isSaved() { return saved; }

    public Student toStudent(Integer id) {
        return new Student(
                id,
                nameField.getText().trim(),
                emailField.getText().trim(),
                courseField.getText().trim(),
                LocalDate.parse(dobField.getText().trim())
        );
    }
}
