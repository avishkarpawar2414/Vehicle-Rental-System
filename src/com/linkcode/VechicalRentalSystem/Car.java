package com.linkcode.VechicalRentalSystem;

public class Car extends Vehicle {
	private int noOfSeats;
	
	Car(String id,int rate,int no){
		super(id,rate);
		this.noOfSeats=no;
	}
	public void displayInfo() {
		
	}

}
