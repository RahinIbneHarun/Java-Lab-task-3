import java.util.Scanner;


public class Main{
	public static void main(String[] args){
	   Scanner obj= new Scanner(System.in);

      System.out.print("How many vehicle number:: ");
      int n = obj.nextInt();

	  obj.nextLine();
	  
	  Vehicle[] v= new Vehicle [n];
	  
	  for(int i=0;i<n;i++){
		 System.out.println("Enter vehicle number:: " + (i+1)+ ":" );


         System.out.print("Enter ID:");
		 int id =obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter owner: ");
		 String owner =obj.nextLine();
		 
		 System.out.print("Enter Brand:  ");
		 String brand=obj.nextLine();
		 
		 
		 System.out.print("Enter Price:");
		 double price =obj.nextDouble();
		 obj.nextLine();
		 
		 System.out.print("Enter Color: ");
		 String color =obj.nextLine();
		 
		 
		 v[i]=new Vehicle();
		 v[i].setId(id);
		 v[i].setOwner(owner);
		 v[i].setBrand(brand);
		 v[i].setPrice(price);
		 v[i].setColor(color);
		 
	

		 
	  }

	   System.out.println("=====All vehicle list Info=======");
	   for(int i= 0; i<n; i++){
		 System.out.println("Vehicle"+(i+1)+":");
		 v[i].show();
		   
	   }
		
		obj.close();
	}
	
}