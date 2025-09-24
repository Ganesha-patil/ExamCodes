/*
Q9. You are given 3 sorted lists. Find all common elements using HashMap.
Example: Input: List1 = [1, 5, 10, 20, 40, 80] List2 = [6, 7, 20, 80, 100]
List3 = [3, 4, 15, 20, 30, 70, 80, 120] Output: [20, 80]

COMP
*/
import java.util.*;

class CommonUsiHMap_Test3Sep18
{
     public static void main(String args[])
    {
	List<Integer> list1 =  new ArrayList<>();
	list1.add(1);
	list1.add(5);
	list1.add(10);
	list1.add(20);
	list1.add(40);
	list1.add(80);

	List<Integer> list2 =  new ArrayList<>();
 
	list2.add(6);
	list2.add(7);
	list2.add(20);
	list2.add(80);
	list2.add(100);

	List<Integer> list3 =  new ArrayList<>();

	list3.add(3);
	list3.add(4);
	list3.add(15);
	list3.add(20);
	list3.add(30);
	list3.add( 70);
	list3.add( 80);
	list3.add( 120);

	HashMap<Integer,Integer> map = new HashMap<>();

	for(int i = 0; i< list1.size(); i++)
	{   
	    int key = list1.get(i);
	    Integer count = map.get(key);
	    if(count==null)
	    {
		map.put(list1.get(i),1);
	    }
	    else
	    {
		map.put(list1.get(i),++count);
	    }
	}
	for(int i = 0; i< list2.size(); i++)
	{   
	    int key = list2.get(i);
	    Integer count = map.get(key);
	    if(count==null)
	    {
		map.put(key,1);
	    }
	    else
	    {
		map.put(key,++count);
	    }
	}

	for(int i = 0; i< list3.size(); i++)
	{   
	    int key = list3.get(i);
	    Integer count = map.get(key);
	    if(count==null)
	    {
		map.put(key,1);
	    }
	    else
	    {
		map.put(key,++count);
	    }
	}



	for(Map.Entry<Integer,Integer> entry : map.entrySet())
	{   if(entry.getValue() > 1)
	    System.out.println(entry.getKey()+"  "+entry.getValue());
	}
    }
}