/*
 Q1. Write a java program to print following pattern. 
 
  0   1   2   3   4 
  1   0   1   2   3 
  2   1   0   1   2 
  3   2   1   0   1 
  4   3   2   1   0 */
class PatternJune
{
  public static void main(String args[])
  {
    
     for(int i=0; i<5; i++)
     {
	for(int j=0; j<5; j++)
	{
	    System.out.print(" "+Math.abs(j-i));
	}
	    System.out.println();
     }
  }
}