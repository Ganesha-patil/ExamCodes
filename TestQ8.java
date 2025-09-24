/* 
   Q8. Given a string, find the first non-repeated character using LinkedHashMap. 
Input: "swiss" 
Output: 'w' 
Hint: Track character counts and preserve insertion order using LinkedHashMap. 
 
   */
import java.util.*;
class TestQ8
{
   public static void main(String args[])
   {	Scanner sc = new Scanner(System.in);
	 System.out.println("enter a String : ");
         String s = sc.nextLine();

	LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
	Integer count=0;
	for(int i=0; i<s.length(); i++)
	{  
	   char ch = s.charAt(i);
	   count = map.get(ch);
	   if(count != null)// if key !null inc count
	  {
		++count;
		map.put(ch,count);
	   }
	   else  //if null then put 0
		map.put(ch,0);

	    
	}
	Set<Map.Entry<Character,Integer>> set = map.entrySet();//to iterate map

	for(Map.Entry<Character,Integer> entry : map.entrySet())//also to iterate map
	{      if(entry.getValue()== 0 )//return count key
		{
		  System.out.println("First unique character is : "+entry.getKey());
		  break;//breaking loop so next quiue is not printed
		}  
              
	}
sc.close();
   }
}