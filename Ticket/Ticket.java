import java.lang.*;

public class Ticket{
	private int id;
	private String name;
	private double price;
	private String seatNum;
	private String time;
	
	public Ticket (){
	}
	
	public Ticket(int id, String name, double price,String seatNum, String time ){
		this.id= id;
		this.name= name;
		this.price= price;
		this.seatNum= seatNum;
		this.time= time;
		
		
		}
	
	public void setId(int id){
		this.id= id;
	}
	public int getId( ){
		return id;
	}
	
	public void setName(String name){
		this.name= name;
	}
	public String getName( ){
		return name;
	}
	
	public void setPrice(double price){
		this.price= price;
	}
	public double getPrice( ){
		return price;
	}
	
	
	public void setSeatNum(String seatNum){
		this.seatNum= seatNum;
	}
	public String getSeatNum( ){
		return seatNum;
	}
	
	
	
	
	public void setTime(String time){
		this.time= time;
	}
	public String getTime( ){
		return time;
	}
	
	
	public void show(){
	System.out.println("Id       :" + id);
	System.out.println("Name     :" + name );
	System.out.println("Price    :" + price );
	System.out.println("seatNum  :" + name );
	System.out.println("Time     :" + time );
	
	}
	
	
	
}
