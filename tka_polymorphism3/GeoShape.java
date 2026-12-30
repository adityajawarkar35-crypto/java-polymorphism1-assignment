package com.tka_polymorphism3;

import java.util.Scanner;

public class GeoShape {
    String shapeName;

    public GeoShape() {
        super();
    }

    public GeoShape(String shapeName) {
        super();
        this.shapeName = shapeName;
    }

    public String getShapeName() {
        return shapeName;
    }

    public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }

    public void acceptData(Scanner scan) {
        System.out.println("Enter shape name :- ");
        this.setShapeName(scan.nextLine());
    }

    public void showData() {
        System.out.println("Shape Name: " + getShapeName());
    }
}