package practicising;
import java.util.Scanner;


public class Basics {

		 String name ;
		 int age ;
		 String cityname;

		 void show (String name,int age,String cityname){
	System.out.println(name);
	System.out.println(age);
	System.out.println(cityname);
}
 public static void main(String []args) {
	 Scanner sc =new Scanner(System.in);
	 Basics b=new Basics();
	 
	    System.out.println("enter name");
	    String name=sc.nextLine();
	    
	    System.out.println("enter age");
	    int age=sc.nextInt();
	    
	    sc.nextLine();
	    
	    System.out.println("enter cityname");
	    String cityname=sc.nextLine();
	    
	    b.show(name,age,cityname);
 }
 
	
 }
