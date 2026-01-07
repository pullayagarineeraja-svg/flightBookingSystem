package com.tcs.flightService;

import java.util.ArrayList;
import java.util.List;

import com.tcs.flight.Flight;

public class FlightServiceImpl implements FlightService {
	private List<Flight> availableFlights;

	public FlightServiceImpl(List<Flight> availableFlights) {
		this.availableFlights = availableFlights;
	}

	@Override
	public List<Flight> searchFlights(String source, String destination, String date) {
		// TODO Auto-generated method stub
		List<Flight> filteredFlights = new ArrayList<>();
		for(Flight flight: this.availableFlights) {
			if(flight.getSource().equalsIgnoreCase(source) && flight.getDestination().equalsIgnoreCase(destination)) {
				filteredFlights.add(flight);
			}
		}
		return filteredFlights;
	}

}
