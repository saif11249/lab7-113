
public abstract class  Medicine {
protected int strength;
protected int usage;
protected int expirationDate;


public Medicine(int strength , int usage , int expirationDate) {
	this.strength = strength;
	this.usage = usage;
	this.expirationDate = expirationDate;
	
}
public abstract boolean  isExpired(int today);
	

	
	
public void dispaly() {
System.out.println("the strength of medicine is:" + strength + " \n the usage of medicine is:" + usage + "\nthe expiration day is:" + expirationDate + "\n is expaired?");
}






}
