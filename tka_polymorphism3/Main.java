package com.tka_polymorphism3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        GeoShape c1 = new Circle();
        c1.acceptData(scan);
        c1.showData();

        GeoShape s1 = new Square();
        s1.acceptData(scan);
        s1.showData();

        GeoShape r1 = new Rectangle();
        r1.acceptData(scan);
        r1.showData();

        GeoShape t1 = new Triangle();
        t1.acceptData(scan);
        t1.showData();

        GeoShape c2 = new Circle();
        c2.acceptData(scan);
        c2.showData();

        Square s2 = new Square();
        s2.acceptData(scan);
        s2.showData();

        GeoShape r2 = new Rectangle();
        r2.acceptData(scan);
        r2.showData();

        scan.close();
    }
}