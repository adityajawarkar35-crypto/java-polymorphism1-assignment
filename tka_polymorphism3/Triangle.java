package com.tka_polymorphism3;

import java.util.Scanner;

public class Triangle extends GeoShape {
    double base;
    double height;

    public Triangle() {
        super();
    }

    public Triangle(double base, double height) {
        super();
        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter base :- ");
        this.setBase(Double.parseDouble(scan.nextLine()));
        System.out.println("Enter height :- ");
        this.setHeight(Double.parseDouble(scan.nextLine()));
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Base: " + getBase() + ", Height: " + getHeight());
    }
}