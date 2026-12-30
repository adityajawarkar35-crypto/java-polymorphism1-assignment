package com.tka_ploymorphism2;

import java.util.Scanner;

public class Animal {
    String animalType;

    public Animal() {
        super();
    }

    public Animal(String animalType) {
        super();
        this.animalType = animalType;
    }

    public String getAnimalType() {
        return animalType;
    }

    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }

    public void acceptData(Scanner scan) {
        System.out.println("Enter animal type :- ");
        this.setAnimalType(scan.nextLine());
    }

    public void showData() {
        System.out.println("Animal Type: " + getAnimalType());
    }
}