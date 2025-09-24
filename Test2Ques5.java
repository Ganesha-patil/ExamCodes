/*
Q5. Write a java Program to calculate overtime pay of 5 employees. The overtime pay rate is
Rs.50/- (per Hour). Daily shift hour time is only 8 hours and 6 days of week. 48 192
Note- for a week only 40 hours of working are allowed. 40 4 160
1. Create class Employee with data member ID, Name, total working, salary, overtime
Set Information by using a parameterized constructor and create a display Information() method to display all information with salary.
2. Create another class name as OverTime with method setEmployee(Employee emp[ ]) and


*/

import java.util.*;

class Employee
{
   private int id;
   private String Name;
   private int total_work;
   private int salary;
   private int overtime;

   Employee(){ }
     Employee(int id, String Name, int total_work, int salary)
     {
	this.id = id;
    	this.Name=Name;
	this.total_work=total_work;
	this.salary=salary;
	this.overtime=overtime;
     }

     public void setId(int id)
     { this.id=id;  }
     public int getId()
     {   return id; }

     public void setName(String Name)
     { this.Name=Name;  }
     public String getName()
     {   return Name; }

     public void setwork(int total_work)
     { this.total_work=total_work;  }
     public int getwork()
     {   return total_work; }

     public void setSalary(int salary)
     { this.salary=salary;  }
     public int getSalary()
     {   return salary; }

      public void setOverTime(int overtime)
     { this.overtime=overtime;  }
     public int getOverTime()
     {   return overtime; }

    public String toString()
	{
		return " id: "+id+" name: "+Name+" work: "+total_work+" salary: "+salary+" Ot: "+overtime;
	}
}

class OverTime
{     Employee emp[] = new Employee[5];

	void setEmployee(Employee emp[])
	{
	     this.emp=emp;
 	}
        void calculateOvertime() 
	{
	   
	    for(int i=0; i<emp.length; i++)
	    {
		
		    int extra = emp[i].getwork()-192;
		    int sal = emp[i].getSalary();
		    if(extra > 160)
		    {   emp[i].setOverTime(160);
				emp[i].setSalary((sal+160*50));
				System.out.println("salary of "+emp[i].getName()+" increased by "+160*50);
		    }
		    else if(extra > 0)
			{
				emp[i].setSalary((sal+extra*50));
				emp[i].setOverTime(extra);
				System.out.println("salary of "+emp[i].getName()+" increased by "+extra*50);
			}
	    }
	}
}
class Test2Ques5
{
  public static void main(String args[])
  {      Scanner sc = new Scanner(System.in);

	Employee emp[] = new Employee[5];
	emp[0] = new Employee(1,"rahul",200,9000);
	emp[1] = new Employee(2,"aatul",192,4000);
	emp[2] = new Employee(3,"rmesh",300,5000);
	emp[3] = new Employee(4,"utiil",110,2000);
	emp[4] = new Employee(5,"lalan",470,3000);



     OverTime ot = new OverTime();
     ot.setEmployee(emp);
     ot.calculateOvertime();
System.out.println(" \n salary after adding overtime salary and overtime hours \n \n");
	for(int i=0 ; i<emp.length; i++)
       {
		// System.out.println(emp[i].getSalary()+"\t"+emp[i].getOverTime()); 
		    System.out.println(emp[i]);
	    }
  }
}
 