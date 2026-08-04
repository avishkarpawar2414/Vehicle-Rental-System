package com.linkcode.VechicalRentalSystem;

public class Bus extends Vehicle{
	private int noOfSeats;
	
	Bus(String id,int rate,int no){
		super(id,rate);
		this.noOfSeats=no;
	}

}
