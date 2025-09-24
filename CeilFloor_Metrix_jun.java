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
 
2. Matrix class :- 
Enter 9 elements for the 3x3 matrix:  
10 25 40  
50 15 20  
30 35 45 
    
 Expected Output : 
   Second max in column 1: 30  
Second max in column 2: 25  
Second max in column 3: 40

	 
*/
class ArrayOperation
{   
    int[] arr;         // For CeilFloor
    int[][] matrix;    // For Matrix

    // 1D array setter
    void setArray(int[] arr) {
        this.arr = arr;
    }

    // 2D array setter
    void setArray(int[][] matrix) {
        this.matrix = matrix;
    }

}

class CeilFloor extends ArrayOperation
{

    void doOperation()
    {   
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
class Matrix extends ArrayOperation {
    void doOperation() {
        System.out.println("\nSecond max in each column:");
        for (int col = 0; col < 3; col++)
	{
            int max = Integer.MIN_VALUE;
            int secondMax = Integer.MIN_VALUE;
            for (int row = 0; row < 3; row++)
	    {
                int val = matrix[row][col];
                if (val > max)
		{
                    secondMax = max;
                    max = val;
                } 
		else if (val > secondMax && val != max)
		{
                    secondMax = val;
                }
            }
            System.out.println("Second max in column " + (col + 1) + ": " + secondMax);
        }
    }
}


class CeilFloor_Metrix_jun
{
    public static void main(String args[])
    {
	int arr[] = new int[]{ 1, 3, 5, 7, 8, 9};
	
	CeilFloor aoCeil = new CeilFloor();
	aoCeil.setArray(arr);
	aoCeil.doOperation();

	int[][] arr2D = {
            {10, 25, 40},
            {50, 15, 20},
            {30, 35, 45}
        };

	Matrix m = new Matrix();
        m.setArray(arr2D);
        m.doOperation();

    }
}