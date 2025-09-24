/* Q2. Write a java program to print this pattern. 
      1  2  3  4  5  6  7  8  9
  1)              0 		// j=5 i=1  mj=9 
  2)           1  0  1 
  3)        2  1  0  1  2 
  4)     3  2  1  0  1  2  3 
  5)  4  3  2  1  0  1  2  3  4
*/

class Pattern_NovJul
{
    public static void main(String args[])
    {
	for(int i=1; i<=5; i++)
	{
	    for(int j=1; j<=9; j++)
	    {
		if( (j<5+i && j>5-i) )
	            System.out.print(" "+Math.abs(5-j));
		else
	            System.out.print("  ");

	    }
        System.out.println();

	}
  
    }
}