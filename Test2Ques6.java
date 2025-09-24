/*Q6. Create class name as ArrayOperation with method name as setArray() and create its Two child classes name as Unique , MergeArray. We need to inherit the ArrayOperation class in Unique , MergeArray and create method. and write the logic.
1. Unique Class : -
Input array elements: 1, 2, 3, 5, 1, 5, 20, 2, 12, 10
Output :
All unique elements in the array are: 3, 20, 12, 10
2. MergeArray class :-
Input -First Array :- 1 2 3 4 5
Second Array :- 6 7 8 9 10
Output - 1 10 2 9 3 8 4 7 5 6 
Not com

*/

import java.util.*;

class ArrayOperation
{  public int arr[];
   void setArray(int arr[])
   {
	    this.arr=arr;
   }
}
class Unique extends ArrayOperation 
{
    Set<Integer> set = new HashSet<>();
    void unique()
    {
	      for(int i=0; i<arr.length; i++)
  	    {
            if(set.contains(arr[i]))
            {
              set.remove(arr[i]);
            }
            else
            {
              set.add(arr[i]);
            }
   	    }
       System.out.println(set);
    }
}
class MergeArray extends ArrayOperation
{    int arr2[];
 
    void set(int arr2[])
    {
      this.arr2=arr2;
    }
    
    void merge()
    {
        int len = arr.length + arr2.length;
        int[] merg = new int[len];
        int start = 0 , end = arr2.length-1 , i=0;
        while(start < arr.length && end >= 0)
        {
            merg[i++] = arr[start++];
            merg[i++] = arr2[end--];
        }
        while(start < arr.length)
        {
            merg[i++] = arr[start++];
        }
        while(end >= 0)
        {
            merg[i++] = arr2[end--];
        }

        for(int num : merg)
          System.out.print(" "+num);
    }

}
class Test2Ques6
{
  public static void main(String args[])
  {
	  int arr[] = new int[]{1, 2, 3, 5, 1, 5, 20, 2, 12, 10};
	  Unique u = new Unique();
	      u.setArray(arr);
	      u.unique();

    arr = new int[]{1, 2, 3, 4, 5};
	  int arr2[] = new int[]{6 ,7, 8, 9, 10};

	  MergeArray m = new MergeArray();
        m.setArray(arr);
        m.set(arr2);
        m.merge();
       
  }
}