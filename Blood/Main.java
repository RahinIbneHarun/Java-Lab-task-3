import java.util.Scanner;


public class Main{
	public static void main(String[] args){
	   Scanner obj= new Scanner(System.in);

      System.out.print("Enter Blood donor number:: ");
      int n = obj.nextInt();

	  obj.nextLine();
	  
	  Blood[] b= new Blood [n];
	  
	  for(int i=0;i<n;i++){
		 System.out.println("Enter Blood donor number:: " + (i+1)+ ":" );


         System.out.print("Enter ID:");
		 int id =obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter Name: ");
		 String name =obj.nextLine();
		 
		 System.out.print("Enter Age:  ");
		 int age=obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter Litter:");
		 double litter =obj.nextDouble();
		 obj.nextLine();
		 
		 System.out.print("Enter Group: ");
		 String group =obj.nextLine();
		 
		 
		 b[i]=new Blood();
		 b[i].setId(id);
		 b[i].setAge(age);
		 b[i].setName(name);
		 b[i].setGroup(group);

		 
	  }

	   System.out.println("=====Bloood Donor Info=======");
	   for(int i= 0; i<n; i++){
		 System.out.println("Stident"+(i+1)+":");
		 b[i].show();
		   
	   }
		
		obj.close();
	}
	
}