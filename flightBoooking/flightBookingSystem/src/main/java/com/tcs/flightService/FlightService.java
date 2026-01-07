package com.tcs.flightService;
import java.util.List;
import com.tcs.flight.Flight;

public interface FlightService {
	public List<Flight> searchFlights(String source, String destination, String date);
}
