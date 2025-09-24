/*
  Q4. Write a java program to find the union and intersection of two arrays. 
  Enter size of first array: 4 
  Enter elements of first array: 
  1 2 3 4 
  Enter size of second array: 3 
  Enter elements of second array: 
  3 4 5 
  Union of arrays: [ 1 , 2 , 3 , 4 , 5 ] 
  Intersection of arrays: [ 3 , 4 ]

	System.out.println("enter value in first array:");
	for(int i=0; i<arr.length; i++)
        {
	   System.out.print("enter value : \n");
	   arr[i] = sc.nextInt();
	}

System.out.println("enter value in second array:\n");

	for(int i=0; i<arr1.length; i++)
        {
	   System.out.print("enter value : \n");
	   arr1[i] = sc.nextInt();
	}




	System.out.println(" \nprinting array insertion :\n");

	for(int i=0; i<arr.length; i++)
        {
	   for(int j=0; j<arr1.length; j++)	 
	  { 
	     if(arr[i] != arr[j])
	System.out.print("\t" +arr[i]);
	  }
       }


*/

import java.util.*;
class TestQ4
{
   public static void main(String args[])
  {
	Scanner sc = new Scanner(System.in);
	int arr[] = new int[]{1 , 2 , 3 , 4 };
	int arr1[] = new int[]{3 ,4 ,5};

	int len = arr.length + arr1.length;
	System.out.println("lanegth is "+len);

	int[] merg = new int[len];
	int i=0,start=0,end=0;
	 while (start < arr.length && end < arr1.length) {
            if (arr[start] <= arr1[end]) {
                merg[i++] = arr[start++];
            } else {
                merg[i++] = arr1[end++];
            }
        }
	 while (start < arr.length) {
            merg[i++] = arr[start++];
        }
	 while (end < arr1.length) {
            merg[i++] = arr1[end++];
        }	

System.out.println("printing array union : \n");

	for(int l=0; l<merg.length-1; l++)
        {
	   if(merg[l] != merg[l+1])
	    {
	      System.out.print("\t"+merg[l]);
	      if(l==merg.length-2)
		System.out.print("\t"+merg[l+1]);
	    }
	}

System.out.println(" \n printing array Insertion :");

	for(int l=0; l<merg.length-1; l++)
    {
	   if(merg[l] == merg[l+1])
	    {
	      System.out.print("\t"+merg[l]);
	     }
	}


   }
}