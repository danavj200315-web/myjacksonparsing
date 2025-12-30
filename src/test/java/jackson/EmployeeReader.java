package jackson;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class EmployeeReader {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		// TODO Auto-generated method stub
		
		FileReader read=new FileReader(new File("C:\\Users\\ramku\\Danav workspace\\jackson\\Employee.json"));
		
		ObjectMapper map=new ObjectMapper();
		JsonNode node=map.readTree(read);
		
		System.out.println(node.toPrettyString());
		
		List<Map<String,Object>> list=map.readValue(new File("C:\\Users\\ramku\\Danav workspace\\jackson\\src\\main\\java\\newpractice\\mydata.json"), new TypeReference<List<Map<String,Object>>>() {
		});
		System.out.println(list);

		

	}

}
