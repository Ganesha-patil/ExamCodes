// DEBUGGING COMMENTS - great for learning & tracing
//System.out.println("in for i ="+i);
//System.out.println("in 1st while i and count="+i+" "+count);
//System.out.println("in 2nd while temp ="+temp);
//System.out.println("in 2nd for j and sum and i and rem="+sum+" "+i+" "+rem);
//System.out.println("in 2nd while sum and i="+sum+" "+i);
/*
   static int getCount(int num)
   {    int count = 1 ;
	while(num > 0)
    	{   
	    count++;
	    num = num / 10;
	}
	return count;
	
     int count = getCount(num);
   }
*/

class StrongNumber
{

    static int getSum(int num)
    { 
	
	int hSum = 0;
	while(num > 0)
    	{  
	   int rem = num % 10;
	   int sum = 1;
	   for( int j=1; j <= rem; j++)
	   {   			
	        sum = sum * j;	 
	   }  
	   	   
	   num = num / 10;
	   hSum = hSum + sum; 
	}
	    return hSum;
    }


  public static void main(String args[]) 
  {
    int no = 150;
    int temp;
    
    for(int i=1; i<no; i++)
    {	
       	int hSum = getSum(i); 
	   if(hSum == i)
	      System.out.println(" Strong Number "+i );
   	   
    }
  }
}