/* Remove duplicates from string */
import java.util.*;
class TestQ5
{
   public static void main(String args[])
   {

	Scanner sc = new Scanner(System.in);
	int arr[] = new int[8];


	for(int i=0; i<arr.length; i++)
        {
	   System.out.print("enter value : \n");
	   arr[i] = sc.nextInt();
	}
	for(int i=0; i<arr.length; i++)
        {
	   for(int j=i+1; j<arr.length; j++)	//assign j i+1 bcz if point same index then all array will zero
	   { 
		if(arr[i] == arr[j])// cheking values on their index
		   arr[j] = 0; // assiging zero if value are same. to j index
	   }
	}
	   System.out.print("array after removed duplicate \n");

	for(int i=0; i<arr.length; i++)
 	  {    if(arr[i] != 0)   //skiping zero values
		System.out.println(arr[i]);
  	  }
sc.close();
   }
}