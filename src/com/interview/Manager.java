package com.interview;

public interface Manager {
    void generateReport();
    default void printReport(){
        System.out.println("Printing Manager report...");
    }
}
