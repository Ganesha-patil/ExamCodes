/*Q10. Write a Java program that reads a sentence from the user and counts the frequency of each word using a HashMap.
The program should:
• Accept a sentence as input.
• Split the sentence into words.
• Use a HashMap to count how many times each word appears.
• Display each word and its frequency.
Input : Java is easy and Java is powerful
Output : Word Frequencies: Java: 2 is: 2 easy: 1 and: 1 powerful: 1
*/

import java.util.*;
class WordFreqCoun_Test3Sep18
{
    public static void main(String args[])
    {
	String s = "Java is easy and Java is powerful";
	String words[] = s.split(" ");
	HashMap<String,Integer> map = new HashMap<>();

	
	for(int i = 0; i<words.length; i++)
	{   
	    String ss = words[i];
	    Integer count = map.get(ss);
	    if(count==null)
	    {
		map.put(ss,1);
	    }
	    else
	    {
		map.put(ss,++count);
	    }
	}

       for(Map.Entry<String,Integer> entry : map.entrySet())
	{   	
	    System.out.println(entry.getKey()+"  : "+entry.getValue());
	} 

    }
}
