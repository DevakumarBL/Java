package oppsLearning;

public class ClassAndObject {
    int EmployId;
    String EmployeName ;
    double EmployeSalary;

    public void EmployeDetails(){
        System.out.println("EmployId :"+EmployId);
        System.out.println("EmployeName :"+EmployeName);
        System.out.println("EmployeSalary :"+EmployeSalary + "LPA");
        System.out.println();
    }
}
class Main{
    public static void main(String[] args) {
        ClassAndObject Emp = new ClassAndObject();
        Emp.EmployId=1;
        Emp.EmployeName="DevaKumar BL";
        Emp.EmployeSalary=8;
        Emp.EmployeDetails();

        ClassAndObject Emp1 = new ClassAndObject();
        Emp1.EmployId=2;
        Emp1.EmployeName="GuruMoorthy A";
        Emp1.EmployeSalary=8;
        Emp1.EmployeDetails();

        ClassAndObject Emp2 = new ClassAndObject();
        Emp2.EmployId=3;
        Emp2.EmployeName="Dharun J";
        Emp2.EmployeSalary=8;
        Emp2.EmployeDetails();
    }
}
