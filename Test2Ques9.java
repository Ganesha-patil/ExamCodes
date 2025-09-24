/*
Q9. Write a Java program using ArrayList, HashMap, and TreeMap to: 
1. Store student names and their marks in 3 subjects. 
2. Calculate total marks for each student and store in a HashMap. 
3. Sort students in ascending order of their total marks using a TreeMap. 
4. Display only those students whose average marks are greater than 60. 
5. Remove students who have scored less than 40 in any subject from the list and re-display 
the result. 
*/
import java.util.*;
class Student 
{
    private String name;
    private int[] marks;
    
    Student(){}
    Student( String name, int[] marks)
    {
        this.name=name;
        this.marks=marks;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for marks
    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    public int getTotal()
    {
        int sum=0;
        for(int i=0; i<marks.length; i++)
        {
            sum = sum + marks[i];
        }
        return sum;
    }

}
    


class Test2Ques9
{
    public static void main(String args[])
    {
        Student s1 = new Student("ajay",new int[]{60,60,40});
        Student s2 = new Student("ijay",new int[]{60,70,10});
        Student s3 = new Student("jaya",new int[]{30,30,30});
        Student s4 = new Student("rama",new int[]{60,50,0});
        Student s5 = new Student("sham",new int[]{30,60,40});

        Map<Integer , String> map = new HashMap<>();
        map.put(s1.getTotal(), s1.getName());
        map.put(s2.getTotal(), s2.getName());
        map.put(s3.getTotal(), s3.getName());
        map.put(s4.getTotal(), s4.getName());
        map.put(s5.getTotal(), s5.getName());
        

        Map<Integer, String> treeMap = new TreeMap<>(map);

        for (Map.Entry<Integer, String> entry : treeMap.entrySet())
        {
System.out.println("Name: " + entry.getValue() + ", Total: "+entry.getKey());
        }
       
    }
}