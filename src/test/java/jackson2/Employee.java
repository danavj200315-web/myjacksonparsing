package jackson2;

import java.util.List;

public class Employee {
	int id;
	String name;
    List<Adrress> address;
	  public Employee(int id, String name, List<Adrress> address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	 public String toString()
	{
		return "id:"+id+" "+"name:"+name;
	}
	 public List<Adrress> getAddress() {
		 return address;
	 }
	 public void setAddress(List<Adrress> address) {
		 this.address = address;
	 }
	
}
