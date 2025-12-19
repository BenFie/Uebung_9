package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PrioListe liste = new PrioListe();
		Patient a = new Patient("Tim", 1);
		Patient b = new Patient("Alex", 10);
		Patient c = new Patient("John", 5);
		
		liste.addPatient(a);
		liste.addPatient(b);
		liste.addPatient(c);
		
		for(Patient p : liste.getMyList()) {
			System.out.println(p.getName() + " " + p.getPrio());
		}
		
		Patient d = new Patient("Dora", 7);
		liste.addPatient(d);
		
		for(Patient p : liste.getMyList()) {
			System.out.println(p.getName() + " " + p.getPrio());
		}
		
		System.out.println("Position von Alex " + liste.getPosition(b));
		System.out.println("Position von Dora " + liste.getPosition(d));
		
		Patient next = liste.getNextPatient();
		System.out.println("Aufgerufen: " + next.getName() + " Prio: " + next.getPrio());
		for(Patient p : liste.getMyList()) {
			System.out.println(p.getName() + " " + p.getPrio());
		}
		
	}

}
