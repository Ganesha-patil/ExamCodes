/*Q9. Write a Java program using ArrayList, HashMap, and TreeMap to: 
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
    String name;
    int marks[];
 
    Student(){}
    Student(String name , int [] marks)
    {
	this.name=name;
	this.marks=marks;
    }

    public void setName(String name){
	this.name=name;
    }
    public void setMarks(int marks[]){
 	this.marks=marks;
    }

 // getters methods

    public String getName(){
	return name;
   }
   public int[] getMarks(){
	return marks;
   }
	
   public float getAvg(){
	int sum = 0;
	float avg = 0;
	for(int i=0; i<marks.length; i++)
	{
	    sum = sum + marks[i];
	}
	avg = (float) sum / (marks.length);

	return avg;
   }
   public boolean lessScore(){
	for(int i=0; i<marks.length; i++)
	{
	    if( marks[i] < 40)
	    {
		return false;
		//break;
	    }
	}
	return true;
   }

}


class UseCollection_NovJul
{
    public static void main(String args[])
    {
        ArrayList<Student> al = new ArrayList<>();

	al.add(new Student("Alice", new int[]{85, 90, 88}));
	al.add(new Student("Bob", new int[]{75, 32, 72}));
	al.add(new Student("Charlie", new int[]{92, 95, 93}));
	al.add(new Student("David", new int[]{60, 33, 63}));
	al.add(new Student("Eva", new int[]{88, 87, 90}));

	HashMap<String,Float> hm = new HashMap<>();
	for(int i=0; i<al.size(); i++)
	{   Student s = (Student) al.get(i);
	    hm.put(s.getName(), s.getAvg());
	}
	
	for(Map.Entry<String,Float> entry : hm.entrySet())
	{
	    System.out.println(entry.getKey()+" : "+entry.getValue()); 
	}
	 
	 System.out.println("\n short using treeMap \n");	
	
	TreeMap<String,Float> tm = new TreeMap<>(hm);

	for(Map.Entry<String,Float> entry : tm.entrySet())
	{
	    System.out.println(entry.getKey()+" : "+entry.getValue()); 
	}

	 System.out.println("\n Display only those students whose avg is more than 75 \n");	

	for(Map.Entry<String,Float> entry : tm.entrySet())
	{   if(entry.getValue() > 75)
	    System.out.println(entry.getKey()+" : "+entry.getValue()); 
	}

	 System.out.println("\n Remove students who have scored less than 40 in any subject \n");	
	 for(int i=0; i<al.size(); i++)
	 {   
	     Student s = (Student) al.get(i);
	     if(!s.lessScore())
	     {
		System.out.println("removed "+s.getName());
		al.remove(i);
	     }     
	 }

    }
}





