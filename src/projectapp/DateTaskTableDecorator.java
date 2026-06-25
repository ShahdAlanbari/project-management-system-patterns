/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;

// Concrete Decorator to add Start Date and End Date columns
public class DateTaskTableDecorator extends TaskTableDecorator {

    public DateTaskTableDecorator(TaskTableComponent decoratedTable) {
        super(decoratedTable);
        addDateColumns();
    }

    private void addDateColumns() {
        JTable table = ((DefaultTaskTable) decoratedTable).getTable();
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        // Add Start Date and End Date columns if they don't already exist
        if (model.findColumn("Start Date") == -1) {
            model.addColumn("Start Date");
        }
        if (model.findColumn("End Date") == -1) {
            model.addColumn("End Date");
        }
    }

    // Method to display Date Picker dialog and update table
    public void showDatePickerDialog(int row) {
        JTable table = ((DefaultTaskTable) decoratedTable).getTable(); // Get the table
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        // Create date pickers for Start and End dates
        JSpinner startDateSpinner = createDateSpinner();
        JSpinner endDateSpinner = createDateSpinner();

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Start Date:"));
        panel.add(startDateSpinner);
        panel.add(new JLabel("End Date:"));
        panel.add(endDateSpinner);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Select Dates",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            Date startDate = (Date) startDateSpinner.getValue();
            Date endDate = (Date) endDateSpinner.getValue();

            // Validate dates
            if (startDate.after(endDate)) {
                JOptionPane.showMessageDialog(null, "Start Date must be before End Date!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Update the table
            model.setValueAt(startDate, row, model.findColumn("Start Date"));
            model.setValueAt(endDate, row, model.findColumn("End Date"));
        }
    }

    // Utility method to create a date spinner
    private JSpinner createDateSpinner() {
        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);
        return dateSpinner;
    }

    @Override
    public void display() {
        super.display();
    }
}
