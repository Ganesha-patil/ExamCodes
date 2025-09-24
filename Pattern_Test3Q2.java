/*Q2. Write a java program to print this pattern.
		    A i=1 j=9   print = 9                 j < 9 - i   
		1 2 1 i=2 j=7-9 print = 7 8 9		      i=5   j=9
	    A B C B A i=3 j=5-9 print = 5 6 7 8 9
	1 2 3 4 3 2 1 i=4 j=3-9 print = 3 4 5 6 7 8 9
    A B C D E D C B A i=5 j=1-9 print = 1 2 3 4 5 6 7 8 9
 
*/

class Pattern_Test3Q2
{
     public static void main(String args[])
    {
        int k = 0;
	for(int i = 1; i<=5; i++)
	{
	    for(int j = 1; j<=9; j++)
	    {
		if(j > 9-(i+k))
		{
		    System.out.print(" *");
		}
		else
		{
		   System.out.print("  ");
		}
	    }
	    k = i ;
	   System.out.println();
	}


    }
}