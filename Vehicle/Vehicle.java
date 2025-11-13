import java.lang.*;

public class Vehicle{
	private int id;
	private String owner;
	private String brand;
	private double price;
	private String color;
	
	
	
	public Vehicle (){
	}
	
	public Vehicle(int id,String owner, String brand, double price, String color ){
		this.id= id;
		this.owner=owner;
		this.brand= brand;
		this.price= price;
		this.color= color;
		
		
		}
	
	
	
	
	public void setId(int id){
		this.id= id;
	}
	public int getId( ){
		return id;
	}
	
	public void setOwner(String owner){
	this.owner=owner;
	}
	public String getOwner( ){
		return owner;
	}
	
	
	public void setBrand(String brand){
		this.brand= brand;
	}
	public String getBrand( ){
		return brand;
	}
	
	public void setPrice(double price){
		this.price= price;
	}
	public double getPrice( ){
		return price;
	}
	
	
	public void setColor(String color){
		this.color= color;
	}
	public String getColor( ){
		return color;
	}
	
	public void show(){
	System.out.println("Id       :" + id);
	System.out.println("Owner    :" + owner);
	System.out.println("Brand    :" + brand );
	System.out.println("Price    :" + price );
	System.out.println("Color    :" + color );
	
	}
	
}
