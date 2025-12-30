package jackson2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExampleJsonFileDriver {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		// TODO Auto-generated method stub
		List<ExampleJsonFIle> l=new ArrayList<>();
		ExampleJsonFIle e1=new ExampleJsonFIle("danav",3);
		l.add(e1);
		File file=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\jackson\\ex.json");
		
		ObjectMapper map=new ObjectMapper();
		map.writerWithDefaultPrettyPrinter().writeValue(file, l);
		
		for(ExampleJsonFIle e:l)
		{
			System.out.println("id:"+e.getId()+"-"+"name:"+e.getName());
		}
		e1.setName("ld");
		map.writerWithDefaultPrettyPrinter().writeValue(file, l);
		for(ExampleJsonFIle e:l)
		{
			System.out.println("id:"+e.getId()+"-"+"name:"+e.getName());
		}
	
		

	}

}
