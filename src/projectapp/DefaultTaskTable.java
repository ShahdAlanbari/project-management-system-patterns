/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectapp;

/**
 *
 * @author 96656
 */


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DefaultTaskTable implements TaskTableComponent {
    private JTable table;
    private DefaultTableModel model;

    public DefaultTaskTable(String[] columns) {
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
    }

    public JTable getTable() {
        return table;
    }

    @Override
    public void display() {
        JScrollPane scrollPane = new JScrollPane(table);
        JFrame frame = new JFrame("Task Table");
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

