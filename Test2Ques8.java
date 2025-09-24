/* Q8. Create a Java program to process a range of numbers using multithreading. 
Requirements: 
1. Accept a number N from the user. 
2. Create two threads: 
o EvenThread: Prints all even numbers from 1 to N and calculates their sum. 
o OddThread: Prints all odd numbers from 1 to N and calculates their product. 
3. Use Thread.join() to ensure both threads complete before the main thread prints 
results. 
4. Display the sum of even numbers and product of odd numbers at the end. 
Logic Operations Involved: 
• Thread creation and execution order 
• Mathematical sum and product calculations 
• Thread coordination 
enter the Number
9  //  1 2 3 4 5 6 7 8 9
sum of even numbers :21
product of odd numbers :945*/

import java.util.*;
class OddThread extends Thread
{
    int n;
    void setNumber(int n)
    {
        this.n=n;
    }
    int prod = 1;
    synchronized public void run()
    {
        for(int i=1; i<=n; i++)
        {
            if(i % 2 != 0)
            {
                prod = prod * i;
            }
        }
        System.out.println("product of odd numbers :"+prod);
    }
}
class EvenThread extends Thread
{
    int n;
    void setNumber(int n)
    {
        this.n=n;
    }
    int sum = 0;
    synchronized public void run()
    {
        for(int i=1; i<=n; i++)
        {
            if(i % 2 == 0)
            {
                sum = sum + i;
            }
        }
        System.out.println("sum of even numbers :"+sum);
    }
}
class Test2Ques8
{
    public static void main(String args[])throws Exception
    {
        //ArrayList<Integer> al = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Number");
        int n = sc.nextInt();
        
        EvenThread et = new EvenThread();
        et.setNumber(n);
        et.start();
        et.join();
        OddThread ot = new OddThread();
        ot.setNumber(n);
        ot.start();
        ot.join();
    }
}