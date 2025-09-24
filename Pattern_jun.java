/* Q2. Write a java program to print this pattern. 
  1 2 3 4 5 6 7 8 9
1         * 
2       * * * 
3     *   *   * 
4   *     *     * 
5 * * * * * * * * * 
6   *     *     * 
7     *   *   * 
8       * * * 
9         * 
 i=9 j=9
*/

class Pattern_jun
{
    public static void main(String args[])
    {
	for(int i=1; i<=9; i++)
	{
	    for(int j=1; j<=9; j++)
	    {   
		if( i==5 || j==5 || j==5-i+1 || j==5+i-1 || i==5+j-1 || j==9-(i-5) )
		{
		    System.out.print(" *");
		}
		else
		{
		    System.out.print("  ");
		}
	
	    }
	  System.out.println();
	}
   
    }
}