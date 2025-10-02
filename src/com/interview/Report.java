package com.interview;

public class Report implements Director, Manager{

    @Override
    public void generateReport() {
        System.out.println("Generating report...");
    }

    @Override
    public void printReport() {
        //Director.super.printReport();
        Manager.super.printReport();
        //System.out.println("Printing report...");
    }

    public static void main(String[] args) {
        Manager manager = new Report();
        manager.generateReport();
        manager.printReport();

        Director director = new Report();
        director.generateReport();
        director.printReport();
    }
}
