/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectapp;

import java.util.HashMap;

/**
 *
 * @author shouq
 */
public class ProjectTypeFactory {
   private static final HashMap<String, ProjectType> projectTypes = new HashMap<>();

  
    
    public static ProjectType getProjectType(String typeName, String description) {
    if (projectTypes.containsKey(typeName)) {
        System.out.println("Reusing ProjectType: " + typeName);
    } else {
        System.out.println("Creating new ProjectType: " + typeName);
    }
    return projectTypes.computeIfAbsent(typeName, key -> new ConcreteProjectType(typeName, description));
}
    
}
