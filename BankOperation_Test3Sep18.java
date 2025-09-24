/* 
Q5. Create an abstract class Customer with attributes: custId, name, and creditScoreHistory (last 5 credit 
scores). 
Create an interface LoanOperations with methods calculateAverageCreditScore(), isEligibleForLoan(), and 
assignRiskLevel(). 

• Implement PersonalCustomer and BusinessCustomer with rules: 
  o Personal: Loan approved if average score ≥ 650 
  o Business: Loan approved if average score ≥ 700 

Additional Requirements: 
1. Store N customers in an array. 
2. Display eligible and non-eligible customers separately. 
3. Display top 3 safest customers (highest credit score). 
4. Calculate average credit score across all customers. 

Explanation: Uses abstraction for customers, interface for credit rules, and includes classification, sorting, 
and averaging. 
*/

import java.util.*;

abstract class Customer {
    private int custId;
    private String name;
    private int[] csh;
    private int score;
    private static Customer[] cust;

    Customer() {}

    Customer(int custId, String name, int[] csh) {
        this.custId = custId;
        this.name = name;
        this.csh = csh;

        for (int i = 0; i < csh.length; i++) {
            score = score + csh[i];
        }
    }

    public int getCustId() {
        return custId;
    }

    public String getName() {
        return name;
    }

    public int[] getCsh() {
        return csh;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public static void setCustArr(Customer[] c) {
        cust = c;
        System.out.println(cust[0] + "  add " + cust);
    }

    public static Customer[] getCustArr() {
        System.out.println("  add " + cust);
        return cust;
    }

    public String toString() {
        return (" id : " + custId + " name : " + name);
    }
}

interface LoanOperations {
    public int calculateAverageCreditScore();
    public boolean isEligibleForLoan();
    public int assignRiskLevel();
}

class PersonalCustomer extends Customer implements LoanOperations {
    int avg;

    public PersonalCustomer(int id, String name, int[] data) {
        super(id, name, data);
    }

    PersonalCustomer() {}

    void print() {
        Customer c[] = Customer.getCustArr();

        for (int i = 0; i < c.length; i++) {
            System.out.println(c[i]);
        }
    }

    public int calculateAverageCreditScore() {
        int total = this.getScore();
        avg = total / 5;
        return avg;
    }

    public boolean isEligibleForLoan() {
        if (this.avg >= 650)
            return true;
        else
            return false;
    }

    public int assignRiskLevel() {
        if (avg < 500)
            return 9;
        else if (avg > 500 && avg < 800)
            return 5;
        else
            return 0;
    }
}

class BusinessCustomer extends Customer implements LoanOperations {
    int avg;

    public BusinessCustomer(int id, String name, int[] data) {
        super(id, name, data);
    }

    public int calculateAverageCreditScore() {
        int total = this.getScore();
        avg = total / 5;
        return avg;
    }

    public boolean isEligibleForLoan() {
        if (this.avg >= 700)
            return true;
        else
            return false;
    }

    public int assignRiskLevel() {
        if (avg < 500)
            return 9;
        else if (avg > 500 && avg < 800)
            return 5;
        else
            return 0;
    }
}

class BankOperation_Test3Sep18 {
    public static void main(String args[]) {
        System.out.println(" \n \n personal  logics \n \n");

        Customer c[] = new PersonalCustomer[5];

        c[0] = new PersonalCustomer(1, "Abhi", new int[]{234, 454, 804, 940, 560});
        c[1] = new PersonalCustomer(2, "Riya", new int[]{920, 345, 678, 910, 432});
        c[2] = new PersonalCustomer(3, "Karan", new int[]{987, 654, 321, 123, 456});
        c[3] = new PersonalCustomer(4, "Sneha", new int[]{111, 222, 333, 444, 555});
        c[4] = new PersonalCustomer(5, "Aman", new int[]{101, 202, 303, 404, 505});

        /*  
        // just tried to setting array but incurred error NullPointer 
        // because printing arr in instance initialize so created method print()
        PersonalCustomer pcT = new PersonalCustomer();
        pcT.setCustArr(c);
        pcT.print();
        */

        for (int i = 0; i < c.length; i++) {
            PersonalCustomer pc = (PersonalCustomer) c[i]; // downcast to access methods
            pc.calculateAverageCreditScore();

            if (pc.isEligibleForLoan()) {
                System.out.println("you can give him loan " + c[i] + "   " + pc.calculateAverageCreditScore() + "  risk : " + pc.assignRiskLevel());
            } else {
                System.out.println("you CAN'T give him loan " + c[i] + "   " + pc.calculateAverageCreditScore() + "  risk : " + pc.assignRiskLevel());
            }
        }

        System.out.println(" \n \n business logics \n \n");

        Customer b[] = new BusinessCustomer[5];

        b[0] = new BusinessCustomer(101, "TechCorp", new int[]{450, 720, 610, 890, 770});
        b[1] = new BusinessCustomer(102, "Foodies Ltd", new int[]{500, 680, 710, 640, 560});
        b[2] = new BusinessCustomer(103, "BuildWell", new int[]{900, 820, 760, 880, 650});
        b[3] = new BusinessCustomer(104, "MediPlus", new int[]{470, 590, 850, 780, 690});
        b[4] = new BusinessCustomer(105, "EduSmart", new int[]{540, 630, 720, 810, 580});

        for (int i = 0; i < b.length; i++) {
            BusinessCustomer bc = (BusinessCustomer) b[i]; // downcast to access methods
            bc.calculateAverageCreditScore();

            if (bc.isEligibleForLoan()) {
                System.out.println("you can give him loan " + b[i] + "   " + bc.calculateAverageCreditScore() + "  risk : " + bc.assignRiskLevel());
            } else {
                System.out.println("you CAN'T give him loan " + b[i] + "   " + bc.calculateAverageCreditScore() + "  risk : " + bc.assignRiskLevel());
            }
        }
    }
}
