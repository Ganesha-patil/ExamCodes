/*
Q7. Problem Statement: 
Create an abstract class Student with attributes roll number, name, and an array of marks (5 
subjects). 
Create an interface ResultOperations with methods calculateTotal(), calculatePercentage(), and 
assignGrade(). 
• Implement UGStudent and PGStudent classes with grading rules: 
o UG: Pass if percentage ≥ 40% 
o PG: Pass if percentage ≥ 50% 
Additional Requirements: 
1. Store details for N students in an array. 
2. Display: 
o List of passed and failed students separately. 
o Top 3 students by percentage. 
o Average marks in each subject. 
Explanation: 
Covers abstraction for common structure, interface for calculations, array processing for N 
students, sorting for top students, and subject-wise aggregation. 
*/
abstract class Student 
{
    private int rollNo;
    private String name;
    private int marks[] = new int[5];
    private int total;
    private float percentage;
    private String status;

    Student()
    {

    }
    Student(int rollNo, String name, int [] marks)
    {
        this.rollNo=rollNo;
        this.name=name;
        this.marks=marks;
    }

    public void setId(int rollNo)
    {
        this.rollNo=rollNo;
    }
    public int getId()
    {
        return rollNo;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }
    public void setMarks(int marks[])
    {
        this.marks=marks;
    }
    public int[] getMarks()
    {
        return marks;
    }
    public void setTotal(int total)
    {
        this.total=total;
    }
    public int getTotal()
    {
        return total;
    }
    public void setPercentage(float percentage)
    {
        this.percentage=percentage;
    }
    public float getPercentage()
    {
        return percentage;
    }
    public void setStatus(String status)
    {
        this.status=status;
    }
    public String getStatus()
    {
        return status;
    }
   
    public String toString()
    {
        return "rollNo : "+rollNo+" name : "+name+" totalmarks : "+total+" percentage : "+percentage+" status : "+status;
    }
}

interface ResultOperations 
{
    // public void setStudents(Student [] s);
    public void calculateTotal();
    public void calculatePercentage();
    public void assignGrade();
}

class UGStudent extends Student implements ResultOperations
{
    Student s[] = new UGStudent[5] ;
    UGStudent(){}
    UGStudent(int id, String name, int [] marks)
    {
        super(id,name,marks);
    }

    void setStudents(Student [] s)
    {
        this.s=s;
    }
    // o UG: Pass if percentage ≥ 40% 
    public void calculateTotal(){
        System.out.println(s);
        for(int i=0; i<s.length; i++)
        {   int marks = 0;
            int [] arr = new int[5];
            arr = s[i].getMarks();

            for(int j=0; j<arr.length; j++)
            {
                marks = marks + arr[j];
            }
            s[i].setTotal(marks);
            // System.out.println(s[i]+" ");
        }
    }
    public void calculatePercentage(){
        for(Student sd : s)
        {   int total = sd.getTotal();
            float per = (total / 5 );
            sd.setPercentage(per);
            if(per >= 40)
            {
                sd.setStatus("pass");
            }
            else{
                sd.setStatus("fail");
            }
            //System.out.println(sd+" "+total);
        }
    }
    public void assignGrade(){
        System.out.println("passed students \n");
        for(Student sd : s)
        {
            if(sd.getStatus().equals("pass"))
                System.out.println(sd);
        }
         System.out.println("\n failed students \n");
        for(Student sd : s)
        {
            if(sd.getStatus().equals("fail"))
                System.out.println(sd);
        }

    System.out.println("\n \n subject-wise aggregation \n");
        int mat[] [] = new int[5][5];
        for(int i=0; i<s.length; i++)
        {
            int agr[] = new int[5];
            agr = s[i].getMarks();
            for(int j=0; j<agr.length; j++)
            {
                mat[i][j] = agr[j];
            }
        }
        int [] subjects = new int[5];
        for(int i=0; i<mat.length; i++)
        {          
            for(int j=0; j<mat[i].length; j++)
            {
                subjects[j] = subjects[j] + mat[i][j];   
            }
            //System.out.println();
        }
        for(int print : subjects)
        {
            System.out.println(print/5.0);
        }

    }
} 
// class PGStudent extends Student implements ResultOperations 
// {
//     Student s[] = new PGStudent[5] ;
//     PGStudent(){}
//     PGStudent(int id, String name, int [] marks)
//     {
//         super(id,name,marks);
//     }

//     // o PG: Pass if percentage ≥ 50%
//      void setStudents(Student [] s)
//     {
//         this.s=s;
//     }
//     public void calculateTotal(){
//         System.out.println(s);
//         for(int i=0; i<s.length; i++)
//         {   int marks = 0;
//             int [] arr = new int[5];
//             arr = s[i].getMarks();

//             for(int j=0; j<arr.length; j++)
//             {
//                 marks = marks + arr[j];
//             }
//             s[i].setTotal(marks);
//             // System.out.println(s[i]+" ");
//         }
//     }
//     public void calculatePercentage(){
//         for(Student sd : s)
//         {   int total = sd.getTotal();
//             float per = (total / 5 );
//             sd.setPercentage(per);
//             if(per >= 50)
//             {
//                 sd.setStatus("pass");
//             }
//             else{
//                 sd.setStatus("fail");
//             }
//             //System.out.println(sd+" "+total);
//         }
//     }
//     public void assignGrade(){
//         System.out.println("passed students \n");
//         for(Student sd : s)
//         {
//             if(sd.getStatus().equals("pass"))
//                 System.out.println(sd);
//         }
//          System.out.println("\n failed students \n");
//         for(Student sd : s)
//         {
//             if(sd.getStatus().equals("fail"))
//                 System.out.println(sd);
//         }
//     }

// } 

class Test2Ques7
{
    public static void main(String args[])
    {   Student [] s = new UGStudent[5];

        s[0] = new UGStudent(101, "Alice", new int[] {85, 30, 35, 90, 78});
        s[1] = new UGStudent(102, "Bobie", new int[] {75, 40, 45, 88, 92});
        s[2] = new UGStudent(103, "Charl", new int[] {30, 50, 55, 10, 35});
        s[3] = new UGStudent(104, "Diana", new int[] {95, 91, 60, 65, 89});
        s[4] = new UGStudent(105, "Ethan", new int[] {60, 20, 25, 72, 68});

        ResultOperations result = new UGStudent();
        UGStudent us = new UGStudent();
        us.setStudents(s);
        result = us;
        result.calculateTotal();
        result.calculatePercentage();
        result.assignGrade();

       
        // result = new PGStudent();
        // PGStudent ps = new PGStudent();
        // us.setStudents(s);
        // result = ps;
        // result.calculateTotal();
        // result.calculatePercentage();
        // result.assignGrade();
    }
}
