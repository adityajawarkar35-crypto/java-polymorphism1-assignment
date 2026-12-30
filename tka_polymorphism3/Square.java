package com.tka_polymorphism3;

import java.util.Scanner;

public class Square extends GeoShape {
    double side;

    public Square() {
        super();
    }

    public Square(double side) {
        super();
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter side :- ");
        this.setSide(Double.parseDouble(scan.nextLine()));
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Side: " + getSide());
    }
}