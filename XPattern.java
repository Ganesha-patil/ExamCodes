/*Q4.Write a java program to print this pattern.
          
*       * 
 *     *  
  *   *   
   * *    
    *     
   * *    
  *   *   
 *     *  
*       * 
                    i=11 j=9
*/
class XPattern
{
  public static void main(String args[])
  {
     for(int i=0; i<11; i++)
     {
	for(int j=0; j<11; j++)
	{
	   if(i==j || (i+j)==10) // j==10-i   i=1 j=5
	   {
		System.out.print("*");
     	   }
	   else
	   {
		System.out.print(" ");
 	   }
	}
		System.out.println();	   
     }

  }
}