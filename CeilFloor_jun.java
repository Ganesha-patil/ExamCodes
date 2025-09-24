/*Q6. Create class name as ArrayOperation with method name as setArray() and create its Two child 
classes name as CeilFloor , Matrix. We need to inherit the ArrayOperation class in CeilFloor, Matrix 
and create method. and write the logic. 
 
1. CeilFloor Class : -  
Expected Output : 
 The given array is : 1 3 5 7 8 9 
 
Number: 0 ceiling is: 1 floor is: -1  
Number: 1 ceiling is: 1 floor is: 1  
Number: 2 ceiling is: 3 floor is: 1  
Number: 3 ceiling is: 3 floor is: 3  
Number: 4 ceiling is: 5 floor is: 3  
Number: 5 ceiling is: 5 floor is: 5  
Number: 6 ceiling is: 7 floor is: 5  
Number: 7 ceiling is: 7 floor is: 7  
Number: 8 ceiling is: 8 floor is: 8  
Number: 9 ceiling is: 9 floor is: 9  
Number: 10 ceiling is: -1 floor is: 9 

	 
*/

class CeilFloor_jun
{
    public static void main(String args[])
    {
	int arr[] = new int[]{ 1, 3, 5, 7, 8, 9};
	
	for (int num = 0; num <= 10; num++)
	{
   	   int ceil = -1;
  	   int floor = -1;

           for (int val : arr) 
	   {
              if (val >= num && (ceil == -1 || val < ceil)) 
	      {
                  ceil = val;
              }
              if (val <= num && (floor == -1 || val > floor)) 
		{
            	    floor = val;
        	}
           }

            System.out.println("Number: " + num + " ceiling is: " + ceil + " floor is: " + floor);
        }


    }
}