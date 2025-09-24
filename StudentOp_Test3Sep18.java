/*Q8. You are given a list of student objects with id, name, and marks. Write a Java program to sort the list:
1.
By descending marks
2.
If marks are equal, sort by ascending name.
Comp
*/
import java.util.*;
class Student
{
    int id;
    String name;
    int marks;

    Student(){  }
    Student(int id ,String name,int marks)
    {
	this.id = id;
	this.name = name;
	this.marks = marks;
    }
 
    public int getId(){
	return id;
    }
    public String getName(){
	return name;
    }
    public int getMarks(){
	return marks;
   }

}
class StudentOp_Test3Sep18
{
    public static void main(String args[])
    {
	ArrayList<Student> list = new ArrayList<>();

	list.add(new Student(1,"rahul",123));
	list.add(new Student(2,"abhi",133));
	list.add(new Student(3,"ram",126));
	list.add(new Student(4,"sham",423));
	list.add(new Student(5,"zila",123));
	
	for(int i=0; i<list.size(); i++)
	{  
	    for(int j=i+1; j<list.size(); j++)
	    {
		if(list.get(i).getMarks() < list.get(j).getMarks())
		{
		   Student temp = list.get(i);
	           list.set(i,list.get(j));
	           list.set(j,temp);
		} 
		else if(list.get(i).getMarks() == list.get(j).getMarks() )
		{
		    if(list.get(i).getName().compareTo(list.get(j).getName()) > 0 )
		    {
			Student temp = list.get(i);
	                list.set(i,list.get(j));
	                list.set(j,temp);
		    } 
		}
	    }

	}

	for(int i=0; i<list.size(); i++)
	{
   	   System.out.println(" id : "+list.get(i).getId()+" name : "+list.get(i).getName()+" marks :  "+list.get(i).getMarks());

	}

    }
}