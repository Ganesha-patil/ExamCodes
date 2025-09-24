/* Q5. Write a java program to find the “ Leaders ” in an array. - A leader in an array is an element which is larger than all the elements to its right side, 
which is what you can see in the above output. 
Input :- arr – { 15 , 18 , 5 , 7 , 9 , 2 } 
Output :- 2 , 9 , 18 
*/

class Leader_jun
{
    public static void main(String args[])
    {
	int [] arr = new int [] { 15 , 18 , 5 , 7 , 9 , 2 };
 

	for(int i=0; i<arr.length; i++)
	{
	    boolean isLead = true;

	    for(int j=i+1; j<arr.length; j++)
	    {
		if(arr[i] < arr[j])
		{
		    isLead = false;
		    break;
		}
	    }
	    if(isLead)
	    {
		System.out.print("  "+arr[i]);
	    }

	}


   }
}