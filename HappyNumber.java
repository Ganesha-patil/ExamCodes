import java.util.*;

class Test2Ques1
{
  public static void main(String args[])
  {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter number");
     int num = sc.nextInt();
     boolean isHappy = false;
     boolean isAdded = true;

   for(int i=0; i<
     Set <Integer>set = new HashSet<>();
     int temp = num;
	while(isAdded)
	{
	  
	  int sum = 0 ;
	    while(temp > 0)
	    {  
		int rem = temp % 10;
		sum = sum + rem * rem;
		temp = temp / 10;
	    }  
		if(sum == 1)
		{   
	 	    isHappy = true;
		    break;
		}

	    isAdded = set.add(sum);
	    if(!isAdded)
	      {  break; }
	    temp = sum;
	}
     if(isHappy) 
	  System.out.println("number is happy : "+num); 
     else
	  System.out.println("number is NOT happy : "+num);

  }
}