/* Q8. Write a program that maintains a Vector of city names. Perform the following: 
1. Insert 5 cities. 
2. Remove the city at index 3. 
3. Insert a new city at index 1. 
4. Display final list. 
*/

import java.util.*;

class VectorOp_jun
{
    public static void main(String args[])
    {
	Scanner sc = new Scanner(System.in);
	Vector<String> v = new Vector<>();
	for(int i=0; i<5; i++)
	{
	    System.out.println("enter city name");
	    String city = sc.nextLine();
	    v.add(city);
	}
		
	    System.out.println(" cities "+v);

	v.remove(3);

	    System.out.println(" cities "+v);

	 v.set(0,"pune");

	    System.out.println(" cities "+v);

     sc.close();
    }
} 