package com.tcs.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tcs.booking.Booking;
import com.tcs.bookingService.BookingService;
import com.tcs.flight.Flight;
import com.tcs.flightService.FlightService;
import com.tcs.passenger.Passenger;
import com.tcs.payment.PaymentService;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ap = new ClassPathXmlApplicationContext("config.xml");
        FlightService flightService = (FlightService) ap.getBean("flightService");
        BookingService bookingService = (BookingService) ap.getBean("bookingService");

        List<Flight> availableFlights = flightService.searchFlights("New York", "Los Angeles", "2025-12-25");
        System.out.println("Available Flights: ");
        for (Flight flight : availableFlights) {
            System.out.println(flight);
        }

        Flight selectedFlight = availableFlights.get(0);

        Passenger passenger = (Passenger) ap.getBean("passenger");

        PaymentService paymentService = (PaymentService) ap.getBean("creditCardPaymentService");

        Booking booking = bookingService.createBooking(passenger, selectedFlight, paymentService);

        // Display the booking confirmation
        if (booking != null) {
            System.out.println("\nBooking Confirmation: ");
            System.out.println(booking);
        } else {
            System.out.println("Payment failed.");
        }
	}

}
