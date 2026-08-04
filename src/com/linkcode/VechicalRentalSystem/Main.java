package com.linkcode.VechicalRentalSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in); 
	static VehicleInventory inventory = new VehicleInventory();
	                                                          
	public static void main(String[] args) {
		initializevecicleinventory();
		boolean flag=true;
		while(flag) {
		System.out.println("--------Vechicle Rental System--------");
		System.out.println("1.Admin\n2.Customer\n3.Exit");
		System.out.println("Enter Your Choice");
		int ch=sc.nextInt();
		switch(ch) {
		case 1->showAdminmenu();
		case 2->showCustomermenu();
		case 3->flag=false;
		}
		}
	}
	private static void initializevecicleinventory() {
		inventory.addVechicle(new Car("C001",5000,4));
		inventory.addVechicle(new Car("C002",4000,4));
		inventory.addVechicle(new Bus("BS01",10000,10));
		inventory.addVechicle(new Bus("BS02",15000,15));
		inventory.addVechicle(new Bike("B001",5000,true));
		inventory.addVechicle(new Bike("B002",5000,false));
		
	}
	private static void showAdminmenu() {
	System.out.println("Enter username");
	String name=sc.next();
	System.out.println("Enter password");
	String pass=sc.next();
	
	if(Admin.authenticate(name,pass)) {
		boolean flag=true;
		while(flag) {
		System.out.println("-------Admin Menu------");
		System.out.println("1.add Vechicle");
		System.out.println("2.Remove Vechicle");
		System.out.println("3.Send vechicle for Maintenance");
		System.out.println("4.Complete Vechicle Maintenance");
		System.out.println("5.show all vechicle info");
		System.out.println("6.Exit");
		System.out.println("Enter choice");
		int ch=sc.nextInt();
		switch(ch) {
		case 1->{
			System.out.println("1.Car");
			System.out.println("2.Bike");
			System.out.println("3.Bus");
			int n=sc.nextInt();
			System.out.println("Enter Vechicle ID");
			String id=sc.next();
			System.out.println("Enter Rental Rate");
			int rate=sc.nextInt();
			switch(n) {
			case 1->{
				System.out.println("Enter no of seats :");
				int no=sc.nextInt();
				Car car =new Car(id,rate,no);
				inventory.addVechicle(car);
			} 
			case 3->{
				System.out.println("Enter no of seats :");
				int no=sc.nextInt();
				Bus bus =new Bus(id,rate,no);
				inventory.addVechicle(bus);
			}
			case 2->{
				System.out.println("helmate available(yes/no)");
				boolean ha=sc.next().equalsIgnoreCase("yes");
				Bike bike =new Bike(id,rate,ha);
				inventory.addVechicle(bike);
			}
			}
		}
		case 2-> {
			System.out.println("Enter Vechicle ID");
			String id=sc.next();
			Vehicle vechical=findVechicalByID(id);
			if(vechical!=null) {
				System.out.println("vechicle Found!");
				inventory.removeVechicle(vechical);
			} else {
				System.out.println("Vechicle Not Found");
			}
		}
		case 3-> {
			System.out.println("Enter Vechicle ID to send for maintenance");
			String id=sc.next();
			Vehicle veh=findVechicalByID(id);
			if(veh!=null) {
				veh.sendforMaintenance();
			} else {
				System.out.println("Vechicle Not Found");
			}
		} 
		case 4-> {
			System.out.println("Enter Vechicle ID to complete maintenance");
			String id=sc.next();
			Vehicle veh=findVechicalByID(id);
			if(veh!=null) {
				veh.completemaintenance();
			} else {
				System.out.println("Vechicle Not Found");
			}
		}
		case 5-> 
			inventory.showAvailableVehicles();
		
		case 6 ->flag=false;
		}
		}
	}
	else {
		System.out.println("Username or password incorrect!");
	}
		
	}
	
	private static Vehicle findVechicalByID(String id) {
		ArrayList<Vehicle> vechicles= inventory.getAllVehicles();
		for(Vehicle veh:vechicles) {
			if(veh.getVehicleId().equalsIgnoreCase(id)) {
				return veh;
			}
		}
		return null;
	}
       
	private static void showCustomermenu(){
		//boolean flag=true;
	//	while(flag) {
		System.out.println("------------Customer Form------------");
		System.out.println("Enter Your Name:");
		String name=sc.next();
		System.out.println("Enter Your Mobile no. :");
		long mobile=sc.nextLong();
		System.out.println("Licescence Available(yes/no) :");
		String la=sc.next();
		boolean licAvailable=la.equalsIgnoreCase("yes");
		
	Customer cust1=new Customer(name,mobile,licAvailable);
		boolean flag=true;
		while(flag) {
	System.out.println("Hello " + name);
	System.out.println("1.show available cars");
	System.out.println("2.show available bikes");
	System.out.println("3.show available buses");
	System.out.println("4.rent a vehicle");
	System.out.println("5.return all rented vehicles");
	System.out.println("6.view rented vehicles");
	System.out.println("7.Exit");
	System.out.println("Enter choice :");
	int ch=sc.nextInt();
	switch(ch) {
	case 1-> {
		inventory.showAvailableVehicles(Car.class);
	}
	case 2-> {
		inventory.showAvailableVehicles(Bike.class);
	}
	case 3-> {
		inventory.showAvailableVehicles(Bus.class);
	}
	case 4-> {
		System.out.println("Enter vechicle ID:");
		String id=sc.next();
		Vehicle vechicle=findVechicalByID(id);
		if(vechicle!=null) {
			System.out.println("Enter no of days:");
			int no=sc.nextInt();
			cust1.rentVechical(vechicle,no);
		}else {
			System.out.println("Vechicle not present");
		}
	}
	case 5-> {  
		cust1.returnAllvechicals();
		}
   case 6-> { 
	cust1.viewrentvechicals();
  }
	case 7-> flag=false;
		}	
	//}
		}
	}}



