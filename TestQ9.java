/*
 Q9. Given a List<Integer> of student scores, write a Java program to: 
• Sort the scores in descending order. 
• Print the top 3 highest unique scores. 
Sample Input: [78, 90, 90, 86, 85, 92, 70, 92] 
Expected Output: 92, 90, 86 

*/
import java.util.*;
class TestQ9
{
   public static void main(String args[])
   {
      List<Integer> li = new ArrayList<>();
	li.add(78);
	li.add(90);
	li.add(86);
	li.add(85);
	li.add(92);
	li.add(70);
	li.add(92);
	
	for(int i=0; i<li.size(); i++)
        {
	   for(int j=i+1; j<li.size(); j++)
	   { 
	      if(li.get(i) < li.get(j))
		{   int temp = li.get(i);
		    li.set(i,li.get(j));
		    li.set(j,temp);

		}
	   }
	} 
	int count = 0;
	for(int i=0; i<li.size(); i++)
        {
	    if(li.get(i) != li.get(i+1))
	    { count++;
	      System.out.println(li.get(i));
	    }
	    if(count == 3)
		break;
	}
   
   }
}