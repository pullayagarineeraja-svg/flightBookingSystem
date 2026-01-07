package com.tcs.bookingService;
import com.tcs.booking.Booking;
import com.tcs.flight.Flight;
import com.tcs.passenger.Passenger;
import com.tcs.payment.PaymentService;

public interface BookingService {
	public Booking createBooking(Passenger passenger, Flight flight, PaymentService paymentService);
}
