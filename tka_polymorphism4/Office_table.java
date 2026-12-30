package com.tka_polymorphism4;

import java.util.Scanner;

public class Office_table extends Table {
    String Office_table;

    public Office_table() {
        super();
    }

    public Office_table(String tables_types) {
        super(tables_types);
    }

    public String getOffice_table() {
        return Office_table;
    }

    public void setOffice_table(String office_table) {
        Office_table = office_table;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter Office_table :- ");
        this.setOffice_table(scan.nextLine());
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Office Table: " + getOffice_table());
    }
}