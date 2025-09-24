/* Q2. Write a java program to print this pattern. 
 
  1 2 3 4 5 
  10 9 8 7 6 
  11 12 13 14 15 
  20 19 18 17 16 
  21 22 23 24 25


*/
class TestQ2
{
   public static void main(String args[])
   {  int count = 0;
   for(int i=0; i<5; i++)
     {
	for(int j=0; j<5; j++)
	{    if(i % 2 == 0)
	     {  count++;
	        System.out.print("   "+(count));	//10 i=1 j=4
	     }					    
	     else
	     { count++;				   		// 10 9 8 7 6 
 	       System.out.print("   "+((i + 1) * 5 - j)); 	// i=1  j=0 1 2 3 4 
	     }			    //(1+1) * 5 - j		// count=6 7 8 9 10
	}			    // 2*5-0
        System.out.println();
    }  
  }


}