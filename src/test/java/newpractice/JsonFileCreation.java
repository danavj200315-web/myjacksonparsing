package newpractice;

public class JsonFileCreation {
	
	String name;
	int id;
	double salary;
	public JsonFileCreation() {}
	
	public JsonFileCreation(String name,int id,double salary)
	{
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	
	
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String toString()
	{
		return "{"+"id="+id+" "+"name="+name+" "+"salary="+salary+"}";
	}

}
