package jackson;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DemoParsing {
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\test\\java\\jackson\\dem.json");
		if(file.createNewFile())
		{
			System.out.println("created");
		}
		else
		{
			System.out.println("already created");
		}
		
		Democls d=new Democls("danav",2);
		Democls d1=new Democls("ld",3);
		List<Democls> l=new ArrayList<Democls>();
		l.add(d);
		l.add(d1);
		ObjectMapper map=new ObjectMapper();

		
		//reading the data from the file
	
   
  for(Democls a1:l)
  {
	  System.out.println("id:"+a1.getId());
	  System.out.println("name:"+a1.getName());
  }
  d1.setName("lld");
	map.writerWithDefaultPrettyPrinter().writeValue(file, l);
	
	 for(Democls a1:l)
	  {
		  System.out.println("id:"+a1.getId());
		  System.out.println("name:"+a1.getName());
	  }		

	
	}
	
}
