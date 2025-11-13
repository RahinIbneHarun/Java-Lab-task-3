import java.lang.*;

public class Blood{
	private int id;
	private String name;
	private double litter;
	private String group;
	private int age;
	
	public Blood (){
	}
	
	public Blood (int id, String name, double litter, String group, int age ){
		this.id= id;
		this.name= name;
		this.litter= litter;
		this.group= group;
		this.age= age;
		
		
		}
	
	
	public void setId(int id){
		this.id= id;
	}
	public int getId( ){
		return id;
	}
	
	public void setName(String name ){
		this.name= name;
	}
	public String getName( ){
		return name;
	}
	
	public void setLitter(double litter){
		this.litter= litter;
	}
	public double getLitter( ){
		return litter;
	}
	
	
	public void setGroup(String group){
		this.group= group;
	}
	public String getGroup( ){
		return group;
	}
	
	
	public void setAge(int age ){
		this.age= age;
	}
	public int getAge( ){
		return age;
	}
	
	public void show(){
	System.out.println("Id       :" + id);
	System.out.println("Name    :" +  name);
	System.out.println("Litter   :" + litter );
	System.out.println("Color    :" + group );
	
	}
}
