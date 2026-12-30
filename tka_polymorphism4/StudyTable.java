package com.tka_polymorphism4;

import java.util.Scanner;

public class StudyTable extends Table {
    String Study_table;

    public StudyTable() {
        super();
    }

    public StudyTable(String tables_types) {
        super(tables_types);
    }

    public String getStudy_table() {
        return Study_table;
    }

    public void setStudy_table(String study_table) {
        Study_table = study_table;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter study_table :- ");
        this.setStudy_table(scan.nextLine());
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Study Table: " + getStudy_table());
    }
}