package com.tka_ploymorphism1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Employee e1 = new Employee();
        e1.acceptData(scan);
        e1.showData();

        scan.close();
    }
}