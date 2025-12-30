package test;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class Arrayrotate {
	public static void main(String[] args) {
	//	rotate array [1,2,3,4,5] by 2 steps -> [4,5,1,2,3]
	/*	input = "automation"; output first repeating -0 first non repeating u 
		 
		find the first repeating and non repeating character */
		
		String s1[]={"Testing","Apple","Benefit"};
		 Map<Character, Integer> m =new LinkedHashMap<Character, Integer>();
		 
		for(String s:s1)
		{
			for(int i=0;i<s.length();i++)
			{
				for(int j=i+1;j<s.length();j++)
				{
					if(s.charAt(i)==s.charAt(j))
					{
						System.out.println("first repeative "+s.charAt(i));
				       
						break;
					}
					break;
				}
				for(int j=i+1;j<s.length();j++)
				{
					if(s.charAt(i)!=s.charAt(j))
					{
						System.out.println("non repeat:"+s.charAt(i));
					break;
					}
					break;
				}
			}
		}
//		 
//		 char ch[]=s.toCharArray()
		 
		 
				 
		
		 
		
		
	}

}
