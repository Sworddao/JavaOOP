package JavaOopQnThree;

public class Main{
    public static void main(String[] args){

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.empID = 1;
        e1.empSalary = 90020.2;
        e1.empName = "Sai";

        e2.empID = 2;
        e2.empSalary = 90010.2;
        e2.empName = "Ing";

        System.out.println(e1.empID);
        System.out.println(e1.empSalary);
        System.out.println(e1.empName);
        System.out.println();
        System.out.println(e2.empID);
        System.out.println(e2.empSalary);
        System.out.println(e2.empName);
        
        if(e1.empSalary > e2.empSalary){
            System.out.println("\n----Employee Details----");
            System.out.println("Employee Name: " + e1.empName + "\nEmployee ID: " + e1.empID + "\nEmployee Salary: " + e1.empSalary);
        }else{
            System.out.println("----Employee Details----");
            System.out.println("Employee Name: " + e2.empName + "\nEmployee ID: " + e2.empID + "\nEmployee Salary: " + e2.empSalary);
        }
    }
}