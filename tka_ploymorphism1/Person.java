package com.tka_ploymorphism1;

import java.util.Scanner;

public class Person {
String name;

public Person() {
	super();
	// TODO Auto-generated constructor stub
}

public Person(String name) {
	super();
	this.name = name;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public void acceptData(Scanner scan2) {
	Scanner scan=new Scanner(System.in);

	System.out.println("Enter name:- ");
	this.setName(scan.nextLine());
}

public void showData() {

	System.out.println(""+getName());
	
}



}
