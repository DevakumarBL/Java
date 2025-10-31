package oppsLearning;

public class ArrayofObject {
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
class MainArrayOfObject{
    public static void main(String[] args) {
        ArrayofObject [] emp = new ArrayofObject[5];
        emp[0] = new ArrayofObject();
        emp[0].EmployId = 1;
        emp[0].EmployeName = "Deva";
        emp[0].EmployeSalary = 8 ;

        emp[1] = new ArrayofObject();
        emp[1].EmployId = 2;
        emp[1].EmployeName = "Guru";
        emp[1].EmployeSalary = 8 ;

        for (ArrayofObject i : emp ){
            i.EmployeDetails();
        }
    }
}
