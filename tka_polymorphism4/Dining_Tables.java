package com.tka_polymorphism4;

import java.util.Scanner;

public class Dining_Tables extends Table {
    String Dining_tables;

    public Dining_Tables() {
        super();
    }

    public Dining_Tables(String dining_tables) {
        super();
        Dining_tables = dining_tables;
    }

    public String getDining_tables() {
        return Dining_tables;
    }

    public void setDining_tables(String dining_tables) {
        Dining_tables = dining_tables;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter dining_table :- ");
        this.setDining_tables(scan.nextLine());
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Dining Table: " + getDining_tables());
    }
}