package h2;
import java.util.ArrayList;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Passenger anna  = new Passenger("Anna", 3, true);
        Passenger ben   = new Passenger("Ben", 5, false);
        Passenger clara = new Passenger("Clara", 1, true);
        Passenger dora  = new Passenger("Dora", 2, false);

        Bus busA = new Bus();
        Bus busB = new Bus();
       
        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        Passenger[] boarding = { dora };
        busA.nextStop(boarding);
        
        ArrayList<Passenger> removed = busA.findPassengersWithoutTickets();
        System.out.println("Ohne Ticket entfernt aus Bus A:");
        printPassengerList(removed);       
       
        String[] transferNames = { "Anna" };
        busA.transferPassengers(busB, transferNames);
       
        busA.nextStop();
       
        ArrayList<Passenger> removedB = busB.findPassengersWithoutTickets();
        System.out.println("Ohne Ticket entfernt aus Bus B:");
        printPassengerList(removedB);       

    }

    private static void printPassengerList(ArrayList<Passenger> list) {
        if (list.isEmpty()) {
            System.out.println("(keine)");
            return;
        }
        for (Passenger p : list) {
            System.out.println("- " + p.getName()
                    + " planned=" + p.getPlanned()
                    + " visited=" + p.getVisited()
                    + " ticket=" + p.getTicket());
        }
		
	}
}

