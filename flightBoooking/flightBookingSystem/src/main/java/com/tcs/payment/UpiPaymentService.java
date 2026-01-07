package com.tcs.payment;

public class UpiPaymentService implements PaymentService {

	@Override
	public boolean makePayment(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Payment done successfully via UPI Id: " + amount);
		return true;
	}

}
