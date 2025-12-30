package jackson2;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StudentDriver1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Student s1=new Student("danav",22,"cs");
		Student s2=new Student("dfn",45,"gfuih");
		Student s3=new Student("dfj",77,"gb");
		
		List<Student> l=new ArrayList<Student>();
		l.add(s1);
		l.add(s2);
		l.add(s3);
				
		//create a folder
//		File file=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\examplefolder");
//		if(file.mkdir())
//		{
//			System.out.println("folder is created");
//		}
//		else
//		{
//			System.out.println("already exists");
//		}
//		//create a json file
		File f2=new File("C:\\Users\\ramku\\Danav workspace\\jackson\\student.json");
		
		//write the data to json file
		ObjectMapper map=new ObjectMapper();
		map.writerWithDefaultPrettyPrinter().writeValue(f2, l);
		
		//read the data from json
	   for(Student s:l)
	   {
		   System.out.println( s.getAge()+" "+s.getName()+" "+s.getDept());
	   }
	   //modify /update the data
	   
	  
	   s1.setAge(2);
	   s1.setName("gk");
	   s1.setDept("be");
	
	
	    
	  
	   System.out.println("after updating value---");
	  map.writerWithDefaultPrettyPrinter().writeValue(f2, l);
	   
	   for(Student s:l)
	   {
		   System.out.println( s.getAge()+" "+s.getName()+" "+s.getDept());
	   }
	   
		
		
	
	       }
	
		
		

	}


