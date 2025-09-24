/*  Q10. Problem: Store integers in a Vector. Remove vl odd numbers and print only even numbers. */

import java.util.*;
class VectorRemoOddNums
{
    public static void main(String args[])
    {
	Vector<Integer> v = new Vector<>();
	v.add(10);
	v.add(20);
	v.add(33);
	v.add(43);
	v.add(10);
	v.add(20);
	v.add(21);
	v.add(30);
	v.add(10);

	for(int i=v.size()-1; i >=0; i--)
	{
	    if(v.get(i) % 2 != 0)
	    {
		v.remove(i);
	    }
	}
	System.out.println(v);

    }
}