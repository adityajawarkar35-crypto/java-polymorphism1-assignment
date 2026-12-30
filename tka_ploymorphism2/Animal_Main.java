package com.tka_ploymorphism2;

import java.util.Scanner;

public class Animal_Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Animal dog = new Dog();
        dog.acceptData(scan);
        dog.showData();

        Animal tiger = new Tiger();
        tiger.acceptData(scan);
        tiger.showData();

        Animal cow = new Cow();
        cow.acceptData(scan);
        cow.showData();

        scan.close();
    }
}