package com.tcs.payment;

public class CreditCardPaymentService implements PaymentService {

	@Override
	public boolean makePayment(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Payment done successfully via credit card: " + amount);
		return true;
	}

}
