package oppsLearning;

class StudentDetails {
    String name;
    int age;

    StudentDetails(String n,int a){
          name = n ;
          age = a ;
    }

//    StudentDetails(String name , int age){
//        this.name = name;
//        this.age = age;
//    }--> constructor
    public void Display(){
        System.out.println("StudentName : "+ name);
        System.out.println("StudentAge : "+age);
    }
}
public class Constructor {
    public static void main(String[] args) {
        StudentDetails sd = new StudentDetails("Devakumar BL",23);
        StudentDetails sd1 = new StudentDetails("GuruMoorthy A" , 24);
        sd.Display();
        System.out.println();
        sd1.Display();
    }
}
