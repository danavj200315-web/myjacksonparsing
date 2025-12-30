package jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Seralize {
	public static void main(String[] args) throws JsonProcessingException {
		ObjectMapper maper=new ObjectMapper();
		Seralizemain s=new Seralizemain();
		s.setId(1);
		s.setName("danav");
		String data=maper.writeValueAsString(s);
		
		System.out.println(data);
	Seralizemain s2=	maper.readValue(data,Seralizemain.class);
	
	System.out.println(s2.getId());
	System.out.println(s2.getName());
		
		
		
	}

}
