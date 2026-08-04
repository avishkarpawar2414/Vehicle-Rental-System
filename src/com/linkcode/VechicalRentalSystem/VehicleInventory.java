package com.linkcode.VechicalRentalSystem;

import java.util.ArrayList;
import java.util.List;

public class VehicleInventory {
	private ArrayList<Vehicle> vechicles=new ArrayList<Vehicle>();


	public void addVechicle(Vehicle veh) {  
		vechicles.add(veh);
//		System.out.println("Vechicle added..");
	}
	
	public void removeVechicle(Vehicle veh) {
		vechicles.remove(veh);
		System.out.println("Vechicle Removed");
	}
	
	public ArrayList<Vehicle> getAllVehicles() {
		return vechicles; 
	}
	
	public void showAvailableVehicles() {
		System.out.println("Vechicle Information");
		System.out.println("|\tvechicle ID|\tRental Rate\t|\tisAvailable\t|");
		System.out.println("-----------------------------------------------");
		for(Vehicle veh:vechicles) {
			System.out.println("|\t"+veh.getVehicleId()+"\t|\t"+veh.getRentalRate()+"\t|\t"+veh.isAvailable());
			System.out.println("----------------------------------------------------------------------------");
		}
	}
	
	public void showAvailableVehicles(Class<?> class1) {
		System.out.println("-------------------------------------");
		System.out.println("Available "+class1.getSimpleName()+"s");
		System.out.println("-------------------------------------");
		
		for(Vehicle veh:vechicles) {
			if(class1.isInstance(veh)&&veh.isAvailable()) {
				System.out.println(veh.getVehicleId()+" || "+veh.getRentalRate());
			}
		}
	} 

}

