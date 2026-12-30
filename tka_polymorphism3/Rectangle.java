package com.tka_polymorphism3;

import java.util.Scanner;

public class Rectangle extends GeoShape {
    double length;
    double breadth;

    public Rectangle() {
        super();
    }

    public Rectangle(double length, double breadth) {
        super();
        this.length = length;
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter length :- ");
        this.setLength(Double.parseDouble(scan.nextLine()));
        System.out.println("Enter breadth :- ");
        this.setBreadth(Double.parseDouble(scan.nextLine()));
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Length: " + getLength() + ", Breadth: " + getBreadth());
    }
}