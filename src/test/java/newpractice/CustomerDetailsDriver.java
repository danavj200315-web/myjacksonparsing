package newpractice;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CustomerDetailsDriver {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		// TODO Auto-generated method stub
	        CustomerDetails c=new CustomerDetails();
	        c.setId(1);
	        c.setName("Danav");
	        c.setRole("testing");

	        CustomerDetails c1=new CustomerDetails();
	        c1.setId(2);
	        c1.setName("jdk");
	        c1.setRole("QA");
	        
	        List<CustomerDetails> list=new ArrayList<CustomerDetails>();
	        list.add(c);
	        list.add(c1);
	        ObjectMapper map=new ObjectMapper();
	        map.writerWithDefaultPrettyPrinter().writeValue(new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\newpractice\\customerdetails.json"),list);
	        
	        //read
	        List<CustomerDetails> l1=map.readValue(new File("C:\\\\Users\\\\ramku\\\\Danav workspace\\\\jackson\\\\src\\\\main\\\\java\\\\newpractice\\customerdetails.json"), new TypeReference<List<CustomerDetails>>() {
			});
	        System.out.println(l1);
	        JsonNode node=map.readTree(new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\newpractice\\customerdetails.json"));
	        System.out.println(node.toPrettyString());
	        List<Map<String, Object> >l2=map.readValue(new File("C:\\\\Users\\\\ramku\\\\Danav workspace\\\\jackson\\\\src\\\\main\\\\java\\\\newpractice\\customerdetails.json"), new TypeReference<List<Map<String,Object>>>() {
			});
	        System.out.println(l2);
	    }

}
