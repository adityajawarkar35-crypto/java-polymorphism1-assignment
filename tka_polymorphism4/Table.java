package com.tka_polymorphism4;

import java.util.Scanner;

public class Table {
    String Tables_types;

    public Table() {
        super();
    }

    public Table(String tables_types) {
        super();
        Tables_types = tables_types;
    }

    public String getTables_types() {
        return Tables_types;
    }

    public void setTables_types(String tables_types) {
        Tables_types = tables_types;
    }

    public void acceptData(Scanner scan) {
        System.out.println("Enter table type :- ");
        this.setTables_types(scan.nextLine());
    }

    public void showData() {
        System.out.println("Table Type: " + getTables_types());
    }
}