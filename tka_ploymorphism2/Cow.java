package com.tka_ploymorphism2;

import java.util.Scanner;

public class Cow extends Animal {
    String milkYield;

    public Cow() {
        super();
    }

    public Cow(String milkYield) {
        super();
        this.milkYield = milkYield;
    }

    public String getMilkYield() {
        return milkYield;
    }

    public void setMilkYield(String milkYield) {
        this.milkYield = milkYield;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter cow milk yield :- ");
        this.setMilkYield(scan.nextLine());
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Cow Milk Yield: " + getMilkYield());
    }
}