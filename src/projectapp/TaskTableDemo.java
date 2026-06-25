/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectapp;

public class TaskTableDemo {
    public static void main(String[] args) {
        // Define columns for the base table
        String[] baseColumns = {"Task Name", "Description", "Subtasks", "Task Type"};

        // Create the base table
        TaskTableComponent baseTable = new DefaultTaskTable(baseColumns);

        // Add Date columns using Decorator
        TaskTableComponent decoratedTable = new DateTaskTableDecorator(baseTable);

        // Display the decorated table
        decoratedTable.display();
    }
}

