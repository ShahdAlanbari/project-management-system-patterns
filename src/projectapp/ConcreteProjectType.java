/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectapp;

/**
 *
 * @author shouq
 */
public class ConcreteProjectType implements ProjectType {
    private final String typeName;
    private final String description;

    public ConcreteProjectType(String typeName, String description) {
        this.typeName = typeName;
        this.description = description;
    }

    public String getTypeName() {
        return typeName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public void displayType() {
        System.out.println("Project Type: " + typeName + " - " + description);
    }
}
