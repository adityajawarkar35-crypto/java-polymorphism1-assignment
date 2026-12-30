package com.tka_polymorphism4;

import java.util.Scanner;

public class Main_table {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Table dining = new Dining_Tables();
        dining.acceptData(scan);
        dining.showData();

        Table study = new StudyTable();
        study.acceptData(scan);
        study.showData();

        Table office = new Office_table();
        office.acceptData(scan);
        office.showData();

        scan.close();
    }
}