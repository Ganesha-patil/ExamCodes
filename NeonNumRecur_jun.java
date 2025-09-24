/* 
Q3. Write a java program to Check If a Number Is a Neon Number or Not Neon number using 
function recursion. 
9 * 9 = 81 : 8+1=9
*/

class NeonNumRecur_jun
{	static int sum = 0;
	static int getRecursion(int sq)
	{
	    
	    int rem = sq%10;
	    sum = sum + rem;
	    sq = sq /10;
	    if(sq > 0)
	    {   //System.out.println("number "+sq);
		return getRecursion(sq);
	    }
	    else
	    {
		return sum;
  	    }
	}

    public static void main(String args[])
    {

 	int num = 9;
	int sq = num * num;
	
	int result = getRecursion(sq);
	if(result == num)
	{
	    System.out.println("number is neon");
	}
	else 
	{
	    System.out.println("number is not neon");
	}

    }
}