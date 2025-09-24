/* 
Q4.  Write a java program to create pojo class name as Employee with the following properties as 
id, name, email, salary to perform. 
  Case 1: Add 5 Records Of Employee. 
  Case 2: Display All Employee Details. 
  Case 3: Update Employee Record By Name. 
  Case 4: Delete Employee Record By salary. 
  Case 5: Search Employee Record By Id.
*/
import java.util.*;
class Employee
{
   private int id ;
   private String name;
   private String email;
   private int salary;

	private static Employee emp[];

    Employee(){   }
    Employee(int id ,String name, String email,int salary)
    {
	this.id = id;
	this.name = name;
	this.email = email;
	this.salary =  salary;
    } 
    public void setId(int id){
	this.id=id; 
    }
    public void setName(String name){
	this.name=name;
    }
    public void setEmail(String email){
	this.email=email;
    }
    public void setSalary(int salary){
	this.salary = salary;
    }

    // getter methods
   
    public int getId(){
	return id;
    }
    public String getName(){
	return name;
    }
    public String getEmail(){
	return email;
    }
    public int getSalary(){
	return salary;
   }
    

   public static void setEmpolyees(Employee e[]){
	emp = e;
   }
   public static Employee[] getEmployees(){
	return emp;
   }

}
//   class for employee operations

class TaskEmployee
{
   Scanner sc1 = new Scanner(System.in);
     Employee[] emp;
 
     void getEmployees()
     {
         emp = Employee.getEmployees();
     }
   
    void PrintEmployees()
    {
	for(Employee e : emp)
	{	if (e.getId() != -1){
		System.out.println(" id :"+e.getId()+" name : "+e.getName()+" email : "+e.getEmail()+" salary : "+e.getSalary());   }
	}
    }
    void updateEmployee()
    {
    	System.out.println("name of employee to update");
	String un = sc1.nextLine();

	for(Employee e : emp)
	{
	    if(e.getName().equals(un))
	    {
    		System.out.println("enter new id ,name ,email ,salary");
		int id = sc1.nextInt();
		sc1.nextLine();
		String name = sc1.nextLine();
		String email = sc1.nextLine();
		int salary = sc1.nextInt();
		
		e.setId(id);
		e.setName(name);
		e.setEmail(email);
		e.setSalary(salary);

	    }

	}
    }
    void deleteteEmployee()
    {
    	System.out.println("salary of employee to delete employee");
	int ds = sc1.nextInt();

	for(Employee e : emp)
	{
	    if(e.getSalary() == ds)
	    {	
		e.setId(-1);
		e.setName("-1");
		e.setEmail("-1");
		e.setSalary(-1);
	    	System.out.println(" employee  deleted");
	    }

	}
    }
    void SearchEmployees()
    {
    	System.out.println("enter employee id search employee");
	int ss = sc1.nextInt();

	for(Employee e : emp)
	{
	    if(e.getId() == ss)
	    {	
		
	    	System.out.println(" employee  found \n");
		System.out.println(" id :"+e.getId()+" name : "+e.getName()+" email : "+e.getEmail()+" salary : "+e.getSalary());
	    }

	}

    }

}

class EmpBasicOp
{
    public static void main(String args[])
    {
	Scanner sc = new Scanner(System.in);
	
	Employee emp[] = new Employee[5];

	emp[0] = new Employee(101, "Alice",   "alice@example.com",   50000);
	emp[1] = new Employee(102, "Bob",     "bob@example.com",     55000);
	emp[2] = new Employee(103, "Charlie", "charlie@example.com", 60000);
	emp[3] = new Employee(104, "Diana",   "diana@example.com",   52000);
	emp[4] = new Employee(105, "Evan",    "evan@example.com",    58000);

	new Employee().setEmpolyees(emp);

	TaskEmployee task = new TaskEmployee();
        task.getEmployees();

	System.out.println("enter your choice  \n    Case 1: Display All Employee Details. \n   Case 2: Update Employee Record By Name. \n   Case 3: Delete Employee Record By salary \n   Case 4: Search Employee Record By Id.\n ");
	int choice = sc.nextInt();
     switch(choice)
     {
	case 1 :
	    task.PrintEmployees();
	break;
	case 2 :
	   task.updateEmployee();	
	   task.PrintEmployees();
	break;
	case 3 :
	   task.deleteteEmployee();
	   task.PrintEmployees();
	break;
	case 4 :
	   task.SearchEmployees();
	break;

     }

     sc.close();
    }
}