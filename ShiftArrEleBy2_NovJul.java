/*
 Q5. Problem: Accept n strings into an array.  
For each string: Reverse manually. Shift each character by 2 in the ASCII table (e.g., a → c, y 
→ {) without using built-in functions. Store encrypted strings in a second array. Then 
decrypt by reversing the process to recover original strings. Key Challenges: Manual ASCII 
manipulation. Maintaining two arrays 
*/
import java.util.*;

 class ShiftArrEleBy2_NovJul
{
    public static void main(String args[])
    {	
	Vector<String> v = new Vector<>();
	Vector<String> coded = new Vector<>();

	v.add("rahul");
	v.add("shinde");
	v.add("gaurya");
	v.add("patil");

	for(int i=0; i<v.size(); i++)
	{    StringBuffer sb = new  StringBuffer();
	    String s = v.get(i);
	    for(int j=0; j<s.length(); j++)
	    {   char ch = (char) ((int) s.charAt(j) + 2);
		sb.append(ch);
	    }
	    String ss = sb.toString();
	    coded.add(ss);
	}
	System.out.println("\n coded array "+coded);
	v.clear();

	for(int i=0; i<coded.size(); i++)
	{    StringBuffer sb = new  StringBuffer();
	    String s = coded.get(i);
	    for(int j=0; j<s.length(); j++)
	    {   char ch = (char) ((int) s.charAt(j) - 2);
		sb.append(ch);
	    }
	    String ss = sb.toString();
	    v.add(ss);
	}

	System.out.println("\n de-coded array "+v);

    }
}