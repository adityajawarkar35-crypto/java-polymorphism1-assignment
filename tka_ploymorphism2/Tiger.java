package com.tka_ploymorphism2;

import java.util.Scanner;

public class Tiger extends Animal {
    String habitat;

    public Tiger() {
        super();
    }

    public Tiger(String habitat) {
        super();
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    @Override
    public void acceptData(Scanner scan) {
        super.acceptData(scan);
        System.out.println("Enter tiger habitat :- ");
        this.setHabitat(scan.nextLine());
    }

    @Override
    public void showData() {
        super.showData();
        System.out.println("Tiger Habitat: " + getHabitat());
    }
}