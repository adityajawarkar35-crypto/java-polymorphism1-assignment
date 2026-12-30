package com.tka_ploymorphism1;

import java.util.Scanner;

public class Employee extends Person {
    int id;

    public Employee() {
        super();
    }

    public Employee(String name) {
        super(name);
    }

    public Employee(int id) {
        super();
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public void acceptData(Scanner scan) { 
        super.acceptData(scan);
        System.out.println("Enter Id :- ");
        this.setId(scan.nextInt());
    }
    @Override
    public void showData() {
        super.showData();
        System.out.println("ID: " + getId());
    }
}