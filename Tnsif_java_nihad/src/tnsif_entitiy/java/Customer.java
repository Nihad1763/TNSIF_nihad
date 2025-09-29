package tnsif_entitiy.java;

public class Customer {
	int id;
	String name;
	int price;

public static void main(String[] args) {
	Customer c1=new Customer();
	c1.id=101;
	c1.name="praveen";
	c1.price=1200;
	System.out.print("ID:"+c1.id+" "+"NAME:"+c1.name+" "+"PRICE:"+c1.price);
	
}
}