package jackson2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class EmployeeDriver {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		List<Employee> l=new ArrayList<Employee>();
		Employee e1=new Employee(1,"danav",new ArrayList<Adrress>());
		Employee e2=new Employee(2,"dfn",new ArrayList<Adrress>());
		
	l.add(e1);
	l.add(e2);
	Adrress a=new Adrress("chennai","tmailnadu");

   
	
	
	//create file json file
	File f1=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\jackson\\employee.json");
		if(f1.createNewFile())
		{
			System.out.println("created");
		}
		else
		{
			System.out.println("already created");
		}
		
		//write the data into json file
		ObjectMapper map=new ObjectMapper();
		map.writerWithDefaultPrettyPrinter().writeValue(f1, l);
		
		//read the data from json file
		
//		Employee d=map.readValue(f1,Employee.class);
//		System.out.println("id:"+d.getId());
//		System.out.println("name"+d.getName());
		
		for(Employee e:l)
		{
			System.out.println("id:"+e.getId());
			System.out.println("name:"+e.getName());
		}
	//update to json file
		e1.setId(3);
		map.writerWithDefaultPrettyPrinter().writeValue(f1, l);
		for(Employee e:l)
		{
			System.out.println("id:"+e.getId());
			System.out.println("name:"+e.getName());
		}
		
	
	}

}
