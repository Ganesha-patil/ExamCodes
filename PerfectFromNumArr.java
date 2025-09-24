/*
Q7. Write a java program to find perfect number from an array. 
  Input Array : arr = {2 , 3 , 4, 6 , 7 , 28} 
 Output : arr = {  6 , 28 }
*/
class PerfectFromNumArr
{

    static int getSum(int num)
    {	int sum = 0;
	for(int i=1; i<=num/2; i++)
	{   
	    if(num % i == 0)
	    {
		sum = sum + i;
 	    }
	}
	return sum;
    }

  public static void main(String args[])
  {
    int arr[] = new int[]{2 , 3 , 4, 6 , 7 , 28} ;
    for(int i=0; i<arr.length; i++)
    {   int sum = getSum(arr[i]) ;
	
	if(sum == arr[i])
	   System.out.println(" Perfect Number "+arr[i]);

    }

  }
}