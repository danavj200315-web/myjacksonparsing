package jackson;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CustomerDriver {

	public static void main(String[] args) throws IOException {
		List<Customer> list=new ArrayList<Customer>();
		
		Customer c1=new Customer("danav","chennai",01);
		Customer c2=new Customer("abcd","madurai",02);
		Customer c3=new Customer("xyz","tvm",3);
		
		
		list.add(c1);
		list.add(c2);
		list.add(c3);
		
		ObjectMapper map=new ObjectMapper();
		
		File file=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\test\\java\\jackson\\customer.json");
		
		if(file.createNewFile())
		{
			System.out.println("created");
		}
		else
		{
			System.out.println("already created");
		}
		
		map.writerWithDefaultPrettyPrinter().writeValue(file, list);
		
		List<Customer> c =map.readValue(file, new TypeReference<List<Customer>>(){});
		
		for(Customer d:c)
		{
			System.out.println("id:"+d.getId()+"-"+"name:"+d.getName()+"-"+"address:"+d.getAddress());
		}
		
		c1.setAddress("tel");
		map.writerWithDefaultPrettyPrinter().writeValue(file, list);
		List<Customer> cc =map.readValue(file, new TypeReference<List<Customer>>(){});
		

		for(Customer d:cc)
		{
			System.out.println("id:"+d.getId()+"-"+"name:"+d.getName()+"-"+"address:"+d.getAddress());
		}
		
		
		
		
		
		
		
		
	}

}
