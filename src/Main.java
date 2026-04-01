
public class Main {
public static void main(String [] args) {
	Panadol [] list = new Panadol[3];
	int expiredCount = 0;
	
	list[0] = new Panadol(40 , 3 , 9);
	list[1] = new Panadol(60 , 1 , 22);
	list[2] = new Panadol(20 , 4 , 10);
	
	
     System.out.println(list[0].calculateDose(64, 7));
     System.out.println(list[1].calculateDose(64, 7));
     System.out.println(list[2].calculateDose(64, 7));
     if(list[0].isExpired(12)) 
    	 expiredCount++;
     if(list[1].isExpired(12)) 
    	 expiredCount++;
     if(list[2].isExpired(12)) 
    	 expiredCount++;
	System.out.println(expiredCount);
}
}
