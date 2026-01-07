package com.tcs.booking;
import com.tcs.flight.Flight;
import com.tcs.passenger.Passenger;

public class Booking {
	private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private double totalFare;
    public Booking() {}
	public Booking(String bookingId, Passenger passenger, Flight flight, double totalFare) {
		this.bookingId = bookingId;
		this.passenger = passenger;
		this.flight = flight;
		this.totalFare = totalFare;
	}
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public Passenger getPassenger() {
		return passenger;
	}
	public void setPassenger(Passenger passenger) {
		this.passenger = passenger;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public double getTotalFare() {
		return totalFare;
	}
	public void setTotalFare(double totalFare) {
		this.totalFare = totalFare;
	}
	public String toString() {
        return "Booking ID: " + bookingId + "\n" + passenger + "\n" + flight + "\nTotal Fare: " + totalFare;
    }
}
