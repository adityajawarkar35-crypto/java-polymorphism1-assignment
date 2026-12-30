package com.tka_polymorphism3;

import java.util.Scanner;

public class Circle extends GeoShape {
    double radius;

    public Circle() {
        super();
    }

    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter radius :- ");
        this.setRadius(Double.parseDouble(scan.nextLine()));
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Radius: " + getRadius());
    }
}