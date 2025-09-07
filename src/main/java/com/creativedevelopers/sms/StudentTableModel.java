package com.creativedevelopers.sms;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class StudentTableModel extends AbstractTableModel {
    private final String[] cols = {"ID", "Name", "Email", "Course", "Date of Birth"};
    private List<Student> data = new ArrayList<>();

    public void setData(List<Student> students) {
        this.data = students;
        fireTableDataChanged();
    }

    public Student getStudentAt(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() { return cols.length; }

    @Override
    public String getColumnName(int column) { return cols[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Student s = data.get(rowIndex);
        switch (columnIndex) {
            case 0: return s.getId();
            case 1: return s.getName();
            case 2: return s.getEmail();
            case 3: return s.getCourse();
            case 4: return s.getDob();
            default: return "";
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
