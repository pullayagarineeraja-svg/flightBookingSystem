package com.tcs.bookingService;
import com.tcs.booking.Booking;
import com.tcs.flight.Flight;
import com.tcs.passenger.Passenger;
import com.tcs.payment.PaymentService;

public class BookingServiceImpl implements BookingService {

	@Override
	public Booking createBooking(Passenger passenger, Flight flight, PaymentService paymentService) {
		// TODO Auto-generated method stub
		double totalFare = flight.getTicketPrice();
		String bookingId = "123456";
		if(paymentService.makePayment(totalFare)) {
			return new Booking(bookingId, passenger, flight, totalFare);
		}
		return null;
	}
}
