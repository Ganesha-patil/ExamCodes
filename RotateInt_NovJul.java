/*Q3. Task: Take an integer n and an integer k. Rotate the number n by k places to the left without 
using arrays or strings. 
Example: n = 123456, k = 2 → output 345612. 


System.out.println("count of n is: "+count+" place : "+place+" first : "+rem+" n num "+n+" rev "+rev+" remain num "+rn);



   */

class RotateInt_NovJul
{
    public static void main(String args[])
    {
	int n = 123456;
	
	int count = 0;
	int temp = n ;
	int rev = 0;
	int rem = 0;
	
	while( temp > 0)
	{    
	    count++;
	    rem = temp % 10;
	    temp = temp / 10;
	    rev = rev * 10 + rem;
	}	    

	int k = 2;
	int r = k;	
	int rn = 0;
	int place = 1;
	while(r > 0)
	{   rn = rn * 10 + (rev % 10);
	    rev = rev / 10;
	    place = place * 10;
		r--;
	}
	temp = rev;
	rev = 0;
	while(temp > 0)
	{
	    rem = temp % 10;
	    rev = rev*10 + rem;
	    temp = temp / 10;
	}
	rev = rev * place + rn ;
	
	System.out.println(" n num "+n+" after rotate "+rev);

	
    }
}