package com.interview;

public interface Director {
    void generateReport();
    default void printReport(){
        System.out.println("Printing Director report...");
    }
}
