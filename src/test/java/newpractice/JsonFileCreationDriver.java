package newpractice;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonFileCreationDriver {

	public static void main(String[] args) throws IOException {
		
		JsonFileCreation data=new JsonFileCreation("danav", 3, 50000.0);
		JsonFileCreation data1=new JsonFileCreation("dj", 2, 55000.0);
		
		List<JsonFileCreation> l1=new ArrayList<JsonFileCreation>();
		l1.add(data);
		l1.add(data1);
		
		File file=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\newpractice\\mydata.json");
		
		if(file.createNewFile())
		{
			System.out.println("file is created");
		}
		else
		{
			System.out.println("already exsist");
		}
		
		ObjectMapper map=new ObjectMapper();
		map.writerWithDefaultPrettyPrinter().writeValue(file, l1);
		TypeReference<List<JsonFileCreation>> tyref=new TypeReference<List<JsonFileCreation>>() {
		};
		
	   List<JsonFileCreation>   list=    map.readValue(file, tyref) ;
	   for(JsonFileCreation j:list)
	   {
//		   System.out.println(j.getId()+"="+j.getName()+"-"+j.getSalary());
//		   j.setId(3);
		   System.out.println(j);
		   
	   }
	   
	   
	   
		
		
		
		
		
	

	}

}
