package h1;
import java.util.ArrayList;

public class PrioListe {

	private ArrayList<Patient> myList = new ArrayList<>();	
	
public void addPatient(Patient p) {
	
	if(myList.size() == 0) {
		myList.add(p);
		return;
	}
	
	for(int i = 0; i < myList.size(); i++) {
		if(p.getPrio() < myList.get(i).getPrio()) {
			myList.add(i, p);
			return;
		}
	}
	myList.add(p);
}
	
public Patient getNextPatient() {
	
	Patient first = myList.get(0);
	
	myList.remove(0);
	
	return first;
}

public int getPosition(Patient p) {
	
	return myList.indexOf(p);
}

public ArrayList<Patient> getMyList() {
    return myList;
}
}
