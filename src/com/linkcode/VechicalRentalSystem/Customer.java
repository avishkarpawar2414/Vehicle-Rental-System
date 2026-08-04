package com.linkcode.VechicalRentalSystem;

import java.util.ArrayList;

public class Customer {
	 String name;
	private long mobileno;
	private boolean islicescneceAvailable;
	private ArrayList<Vehicle> rentedVechicle=new ArrayList<>();
	
	public Customer(String name, long mobile, boolean islicescneceAvailable) {
		super();
		this.name = name;
		this.mobileno = mobile;
		this.islicescneceAvailable = islicescneceAvailable;
		this.rentedVechicle = new ArrayList<Vehicle>();
	}
	
	public void rentVechical(Vehicle vechicle,int no) {
		if(vechicle.isAvailable()) {
			vechicle.rent(this,no);
			rentedVechicle.add(vechicle);
			System.out.println("Vehicle Rented Successfully.");
		} else {
			System.out.println("Vechicle is not available!");
		}
	}
	
	public void returnAllvechicals() {

	    rentedVechicle.forEach(val -> {
	        val.returnvechical();
	    });

	    rentedVechicle.clear();

	    System.out.println("All Vehicles Returned Successfully.");
	}
	
	public void viewrentvechicals() {
		
		System.out.println("\nRented Vehicles : ");
		System.out.println("-----------------------------------------------");
		System.out.println("| Vechicle id\t |Rented rate\t |Rented days\t |");
		System.out.println("-----------------------------------------------");
		for(Vehicle val:rentedVechicle) {
			System.out.println("| "+ val.getVehicleId()+"\t\t" +
		                       "| "+val.getRentalRate()+"\t\t"+
					           "| "+val.getRentedDays()+"\t\t |");
			
	}
		System.out.println("-----------------------------------------------");
	
	}
}
