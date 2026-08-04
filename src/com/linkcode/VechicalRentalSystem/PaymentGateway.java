package com.linkcode.VechicalRentalSystem;

public class PaymentGateway {

	public static boolean processPayment(double totalBill) {
		System.out.println(totalBill+"Processing Payment.......");
		try {
			Thread.sleep(2000);
			
			System.out.println("Payment Done");
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
