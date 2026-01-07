package com.tcs.flight;

public class Flight {
	private String flightId;
    private String airlineName;
    private String source;
    private String destination;
    private String departureTime;
    private double ticketPrice;
    
    public Flight() {
    	
    }
  
	public Flight(String flightId, String airlineName, String source, String destination, String departureTime,
		double ticketPrice) {
		this.flightId = flightId;
		this.airlineName = airlineName;
		this.source = source;
		this.destination = destination;
		this.departureTime = departureTime;
		this.ticketPrice = ticketPrice;
	}
	public String getFlightId() {
		return flightId;
	}
	public void setFlightId(String flightId) {
		this.flightId = flightId;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	
	public String toString() {
		return "Flight ID: " + flightId + ", Airline: " + airlineName + ", Source: " + source + ", Destination: " + destination + 
	               ", Departure: " + departureTime + ", Price: " + ticketPrice;
	}
}
