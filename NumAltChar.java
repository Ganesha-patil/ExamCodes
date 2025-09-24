/*
Q3. Write a java program to print a series of alternating characters and numbers such that :                       
 Input n=5; 
Output : A 1 B 4 C 9 D 16 E 25.
*/

class NumAltChar
{
   public static void main(String args[])
   {
	int n = 5;
	char ch = 'A';

	for(int i=1; i<=n; i++)
	{
	  System.out.print((ch++)+" "+i*i+" " );
	}
   }
}