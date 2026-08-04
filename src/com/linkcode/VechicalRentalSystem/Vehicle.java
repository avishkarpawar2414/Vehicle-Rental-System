package com.linkcode.VechicalRentalSystem;

public class Vehicle {
	 private String vehicleId;
	 private int rentalRate;
	 private boolean isAvailable;
	 private int rentedDays;
	 private boolean underMaintenance;
	 public Vehicle(String vehicleId, int rentalRate) {
		super();
		this.vehicleId = vehicleId;
		this.rentalRate = rentalRate;
		this.isAvailable = true;
		this.rentedDays = rentedDays;
		this.underMaintenance = false;
	 }
	 
     public void rent(Customer customer,int no) {
		 if(this.isAvailable) {
			 double totalBill=no*rentalRate;
			 if(PaymentGateway.processPayment(totalBill)) {
				 isAvailable=false;
				 rentedDays=no;
				 EmailService.sendBookingconfirmation(this,customer);
			 } else {
				 System.out.println("payment not Done");
			 }
		 }
	 }
	 
	 public void returnvechical() {
		  isAvailable = true;

		    rentedDays = 0;
	 }
	 
	 public void sendforMaintenance() {
		 if(this.isAvailable) {
			 this.isAvailable=false;
			 this.underMaintenance=true;
			 System.out.println("Vechicle Sent!");
		 } else {
			 System.out.println("Already in under Maintenance");
		 }
	 }
	 
	 public void completemaintenance() {
		 if(underMaintenance){

			    underMaintenance=false;
			    isAvailable=true;

			    System.out.println("Maintenance Completed.");

			}else{

			    System.out.println("Vehicle is not under maintenance.");
			}
	 }
	 
	 public String getVehicleId() {
		 return vehicleId;
	 }
	 public int getRentalRate() {
		 return rentalRate;
	 }
	 public boolean isAvailable() {
		 return isAvailable;
	 }
	 public int getRentedDays() {
		 return rentedDays;
	 }
	 public boolean isUnderMaintenance() {
		 return underMaintenance;
	 }
	 
	


}
