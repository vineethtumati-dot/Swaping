package practicising;

public class Swap {

	int a =1111;
	int b=2222;
	
	public static void main(String[] args) {
		Swap t=new Swap(); //non static variables are not directly accesses in static method
		
		System.out.println("Before Swaping");
		System.out.println("a ="+t.a+" and "+"b ="+t.b);
		int temp =t.a;   //temporary variable with ref
		t.a=t.b; // 
		t.b=temp;
		System.out.println("After Swaping");
		System.out.println("a ="+t.a+" and "+"b ="+t.b);
	}

}