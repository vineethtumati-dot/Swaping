package practicising;

public class Swapp {
	
	static int a=30;  //static variables
	static int b=60;
	
	public static void main(String[] args) {
		System.out.println("Before Swaping");
		System.out.println("a ="+a+" and "+"b ="+b);
		int temp =a;
		a=b;
		b=temp;
		System.out.println("After Swaping");
		System.out.println("a ="+a+" and "+"b ="+b);
	}

}
