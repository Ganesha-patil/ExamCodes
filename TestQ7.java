/* while(i < s1 && j >= 0) 
         {
            merged[index++] = a1[i++];
            merged[index++] = a2[j--];
         }

        while(i < s1) 
        {
            merged[index++] = a1[i++];
        }
       
        while(j >= 0) 
        {
            merged[index++] = a2[j--];
        }
*/
import java.util.*;
public class TestQ7
{
    public static void main(String x[]) 
    {
        Scanner sc = new Scanner(System.in);//Scanner class
        
        //input array1 from user
        System.out.println("Enter size of Array 1: ");
        int s1 = sc.nextInt();
        System.out.println("Enter elements in Array 1: ");
        int[] a1 = new int[s1];
        for (int i = 0; i < s1; i++) 
        {
            a1[i] = sc.nextInt();
        }

        //input array2 from user
        System.out.println("Enter size of Array 2: ");
        int s2 = sc.nextInt();
        System.out.println("Enter elements in Array 2: ");
        int[] a2 = new int[s2];
        for (int i = 0; i < s2; i++) 
        {
            a2[i] = sc.nextInt();
        }

        //declared a new array merged to store elements from both arrays
        int merged[] = new int[s1 + s2];
        int index = 0;
        int i = 0;
        int j = s2 - 1;

     	    while(i < s1 || j>=0) // 0 4
           {
              if(i<s1)// 0 < 4 
		  merged[index++] = a1[i++];    // 1  1
	      if(j>=0)				// 4 >=0 
	          merged[index++] = a2[j--];   // 2 3
           }
       
     
        
        System.out.println("Merged Array: ");
        for (int k = 0; k < merged.length; k++) 
        {
            System.out.print(merged[k] + " ");
         }
sc.close();
        
    }
}