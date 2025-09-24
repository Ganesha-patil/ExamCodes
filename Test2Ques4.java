/*Q4. Write a java program to create pojo class name as Employee with the following properties as id, name, email, salary to perform.
Case 1: Add 5 Records Of Employee.
Case 2: Display All Employee Details.
Case 3: Update Employee Record By Name.
Case 4: Delete Employee Record By salary.

*/

import java.util.*;

class Employee
{
   private int id;
   private String name;
   private int salary;
   private String email;

     Employee(){ }
     Employee(int id, String name, String email, int salary)
     {
	    this.id = id;
    	this.name=name;
	    this.salary=salary;
		this.email=email;
     }

     public void setId(int id)
     { this.id=id;  }
     public int getId()
     {   return id; }

     public void setName(String name)
     { this.name=name;  }
     public String getName()
     {   return name; }

     public void setEmail(String email)
	 {
		this.email=email;
	 }
	 public String getEmail()
	 {
		return email;
	 }

     public void setSalary(int salary)
     { this.salary=salary;  }
     public int getSalary()
     {   return salary; }

     public String toString()
	 {
		return " id: "+id+" name: "+name+" email: "+email+" salary: "+salary;
	 }
}

class Test2Ques4
{
  public static void main(String args[])
  {	Scanner sc = new Scanner(System.in);
	ArrayList<Employee> empArr = new ArrayList<>();
	Employee emp[] = new Employee[5];
	//emp[0] = new Employee(1,"rahul",100,9000);
	//emp[1] = new Employee(2,"ahul",190,4000);
	//emp[2] = new Employee(3,"hul",300,5000);
	//emp[3] = new Employee(4,"ul",90,2000);
	//emp[4] = new Employee(5,"l",70,3000);

		
	do{
		System.out.println("enter you choice \n Case 1: Add 5 Records Of Employee.\n Case 2: Display All Employee Details.\n Case 3: Update Employee Record By Name.\n Case 4: Delete Employee Record By salary.\n 5: exit");
	int choice = sc.nextInt();
	switch(choice)
	{
  	   case 1:
	      
	       for(int i=0; i<emp.length; i++)
	       {
	    		System.out.println("Enter id, name, email, salary:");
				int id = sc.nextInt();
				sc.nextLine();
				String name = sc.nextLine();
				String email = sc.nextLine();
				int salary = sc.nextInt();
		   		sc.nextLine();
				emp[i] = new Employee(id, name, email, salary);
				
				empArr.add(emp[i]);
	    	}
	   break;
	   case 2:
			for(int i=0; i<empArr.size(); i++)
			System.out.println(empArr.get(i));

		break;
	   case 3 :
			System.out.println("enter name of employee you want to update");
			sc.nextLine();
			String uName = sc.nextLine();
			boolean isUpdated = false;
			for(int i=0; i<empArr.size(); i++)
			{
				if(empArr.get(i).getName().equals(uName))
				{
					System.out.println("Enter id, name, email, salary:");
					int id = sc.nextInt();
					sc.nextLine();
					String name = sc.nextLine();
					String email = sc.nextLine();
					int salary = sc.nextInt();
		   		sc.nextLine();

				empArr.get(i).setId(id);
				empArr.get(i).setName(name);				
				empArr.get(i).setEmail(email);
				empArr.get(i).setSalary(salary);	

					isUpdated = true;
					break;			
				}
			}
			if(isUpdated)
				System.out.println("employee updated......");
			else
				System.out.println("employee not  in list......");

		break;
		case 4 :
			System.out.println("enter salary of employee you want to delete");
			sc.nextLine();
			int dSal = sc.nextInt();
			boolean isdeleted = false;
			for(int i=0; i<empArr.size(); i++)
			{
				if(empArr.get(i).getSalary() == dSal)
				{
					empArr.remove(empArr.get(i));
					isdeleted=true;
					break;
				}
			}
			if(isdeleted)
				System.out.println("employee deleted......");
			else
				System.out.println("employee not  in list......");

		break;
		case 5:
			System.exit(0);
		break;
	}

	}while(true);	

  }
}