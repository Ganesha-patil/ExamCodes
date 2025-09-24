/*Create an abstract class StringProcessor with the following abstract methods: 
1. String findMaxOccurringChar(String input) 
2. String reverseWords(String input) 
Then, create a concrete class MyStringProcessor that extends StringProcessor and implements the logic 
for each method. 
Requirements: 
• findMaxOccurringChar: Find the character that appears the maximum number of times in the string 
and return it as a string. If multiple characters have the same max frequency, return the first one 
found.   
Example: input = "ababc" → output = "a" 
• reverseWords: Reverse the order of words in a sentence, keeping each word intact. Words are 
separated by spaces. 
Example: input = "Java is awesome" → output = "awesome is Java" 
*/
import java.util.*;
abstract class StringProcessor
{
   abstract String findMaxOccurringChar(String input); 
   abstract String reverseWords(String input);
}
class Logic extends StringProcessor
{
    String findMaxOccurringChar(String str) 
    {    Map<Character, Integer> map = new HashMap<Character, Integer>();
	Integer count = 1 ;
	
	for(int i=0; i<str.length(); i++)
	{   char ch = str.charAt(i);
	    if(map.get(ch) == null)
	        map.put(ch,0);
	    else
	    {   count = map.get(ch);
		map.put(ch,++count);
	    }
	
	}
	return " ";
    }
    String reverseWords(String str)
    {   String display =" ";
	String words[] = str.split(" ");
	for(int i=words.length-1; i >= 0; i--)
	{
	    //display = display + new StringBuilder(words[i]).reverse().toString();
	    display = display +" "+ words[i];
	    
	}
	return display;
    }
}
class StringLogic
{
  public static void main(String args[])
  {
     String str = "Java is awesome";
     
     Logic logic = new Logic();
     str = logic.findMaxOccurringChar(str);
     str = logic.reverseWords(str);
      System.out.println(str);
  }
}