/*Q9. Write a program using ArrayList to store exam marks of students. Take a number from the user 
and count how many times it appears in the list. 
Explanation: 
• Store marks in an ArrayList. 
• Traverse the list using a loop. 
• Compare each element with the user input and maintain a count. 
• Demonstrates searching and frequency counting using ArrayList.
*/
import java.util.*;
class StudentMarksAl
{
    public static void main(String args[])
    {
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(10);
	al.add(20);
	al.add(20);
	al.add(30);
	al.add(10);

	int val = 30;
	int count=0;
	for(int num : al)
	{  if(num == val)
	   count++;
	}
System.out.println(" marks accured : "+count+" times");



    }
}