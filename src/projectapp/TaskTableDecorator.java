/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectapp;

import javax.swing.*;

// Abstract Decorator for Task Table
public abstract class TaskTableDecorator implements TaskTableComponent {
    protected TaskTableComponent decoratedTable;

    public TaskTableDecorator(TaskTableComponent decoratedTable) {
        this.decoratedTable = decoratedTable;
    }

    @Override
    public void display() {
        decoratedTable.display();
    }
}
