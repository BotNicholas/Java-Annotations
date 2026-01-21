package org.botnicholas.projects;

import org.botnicholas.projects.annotations.processors.LogClassNameProcessor;

import java.net.URISyntaxException;

public class Main {
    public static void main(String[] args) throws URISyntaxException, ClassNotFoundException {
        System.out.println("\tALL CLASSES:");
        LogClassNameProcessor.startProcessing(""); //classes from classes and otherclasses packages
        System.out.println("\tCLASSES:");
        LogClassNameProcessor.startProcessing("org.botnicholas.projects.classes"); //classes only from classes package
        System.out.println("\tOTHER CLASSES:");
        LogClassNameProcessor.startProcessing("org.botnicholas.projects.otherclasses"); //classes only from classes otherclasses
    }
}