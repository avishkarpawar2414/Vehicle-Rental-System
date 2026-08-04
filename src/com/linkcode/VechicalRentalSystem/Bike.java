package com.linkcode.VechicalRentalSystem;

public class Bike extends Vehicle{
	
	private boolean helmateAvailable;
	Bike(String id,int rate,boolean ha){
		super(id,rate);
		this.helmateAvailable=ha;
		}
	public void displayInfo() {
		
	}

}
