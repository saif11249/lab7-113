
public class Panadol extends Medicine implements PainKiller {

	
public  	Panadol(int strength , int usage , int expirationDate) {
		super(strength , usage , expirationDate);
		
	}
	
public double calculateDose(int weight , int period){
	
	return (strength * usage * period) / weight;
}

public boolean isExpired(int today) {
	
		return today > expirationDate;
}
public void display() {
System.out.println("the strength of medicine is:" + strength + " \n the usage of medicine is:" + usage + "\nthe expiration day is:" + expirationDate);

	
}



}
