package h2;
import java.util.ArrayList;

public class Bus {

	private ArrayList<Passenger> passengers = new ArrayList<>();
	
	public Bus() {
		passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		
		passengers.add(p);
	}
	
	private void exitBus() {
		
		for(int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i);
			if(p.getPlanned() == p.getVisited()) {
				passengers.remove(i);
			}
		}
	}
	
	public void nextStop(Passenger[] boarding) {
	
		for(Passenger p : passengers) {
			p.plusVisited();
		}
		
		exitBus();
		
		for(Passenger p : boarding) {
			enterBus(p);
		}
	}
	
	public void nextStop() {
		
		for(Passenger p : passengers) {
			p.plusVisited();
		}
		
		exitBus();
		
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		
		ArrayList<Passenger> NoTicket = new ArrayList<>();
		
		for(int i = 0; i < passengers.size();) {
			Passenger p = passengers.get(i);
			
			if(!p.getTicket()) {
				NoTicket.add(p);
				passengers.remove(i);
			}else {
				i++;
			}
		}
		
		return NoTicket;
		
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {

	for(int i = 0; i < passengers.size();) {
		Passenger p = passengers.get(i);
		
		boolean ShouldTransfer = false;
		
		for(String name : passengerNames) {
			if(name != null && name.equals(p.getName())) {
				ShouldTransfer = true;
				break;
			}
		}
		
		if(ShouldTransfer) {
			otherBus.enterBus(p);
			passengers.remove(i);
		}else {
			i++;
		}
	}
	}
}
