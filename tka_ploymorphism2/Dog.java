package com.tka_ploymorphism2;

	import java.util.Scanner;

	public class Dog extends Animal {
	    String breed;

	    public Dog() {
	        super();
	    }

	    public Dog(String breed) {
	        super();
	        this.breed = breed;
	    }

	    public String getBreed() {
	        return breed;
	    }

	    public void setBreed(String breed) {
	        this.breed = breed;
	    }

	    @Override
	    public void acceptData(Scanner scan) {
	        super.acceptData(scan);
	        System.out.println("Enter dog breed :- ");
	        this.setBreed(scan.nextLine());
	    }

	    @Override
	    public void showData() {
	        super.showData();
	        System.out.println("Dog Breed: " + getBreed());
	    }
	}

