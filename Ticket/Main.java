import java.util.Scanner;


   

public class Main{
	public static void main(String[] args){
	   Scanner obj= new Scanner(System.in);

      System.out.print("How many ticket you want???:: ");
      int n = obj.nextInt();
      obj.nextLine();
	  
	  Ticket[] t= new Ticket [n];
	  
	  for(int i=0;i<n;i++){
		 System.out.println("Enter  tickt details:: " + (i+1)+ ":" );


         System.out.print("Enter ID:");
		 int id =obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter Name: ");
		 String name =obj.nextLine();
		 
		 System.out.print("Enter Price:  ");
		 double price=obj.nextDouble();
		 obj.nextLine();
		 
		 System.out.print("Enter Seat number:");
		 String seatNum =obj.nextLine();
		 
		 System.out.print("Enter Time: ");
		 String time =obj.nextLine();
		 


		 
		 
		 t[i]=new Ticket();
		 t[i].setId(id);
		 t[i].setName(name);
		 t[i].setPrice(price);
		 t[i].setSeatNum(seatNum);
		 t[i].setTime(time);

		 
	  }

	   System.out.println("=====All Ticket Details =======");
	   for(int i= 0; i<n; i++){
		 System.out.println("Stident"+(i+1)+":");
		 t[i].show();
		   
	   }
		
		obj.close();
	}
	
}