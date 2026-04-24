package practicising;

public class Swapppp {
	
	static int a=50;
	static int b=10;
	
	public static void main(String[] args) {
		
		System.out.println("Before Swaping");
		System.out.println("a ="+a+" and "+"b ="+b);
		
		b=a+b;
		a=b-a;
		b=b-a;
		
		System.out.println("After Swaping");
		System.out.println("a ="+a+" and "+"b ="+b);
		
	}

}
