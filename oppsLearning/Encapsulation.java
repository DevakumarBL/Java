package oppsLearning;

class Employee{
   private final String name;
   private final int age;

    public Employee(String name, int age){
        this.name = name;
        this.age = age;
    }


    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
}

public class Encapsulation{
    public static void main(String[] args) {
        Employee emp = new Employee("deva",23);

      System.out.println(emp.getName());
       System.out.println(emp.getAge());
    }
}
