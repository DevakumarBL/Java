package oppsLearning;

class parent{
    void display(){
        int a = 10;
        int b = 5;
        int c = a+b;
        System.out.println("Addition Of Two Numbers Parent:"+c);
    }
}
class child extends parent {
    void display() {
        int a = 10;
        int b = 5;
        int c = a + b;
        System.out.println("Addition Of Two Numbers Child:" + c);
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        child obj = new child();
        obj.display();

        parent obj1 = new child();
        obj1.display();

        parent obj2 = new parent();
        obj2.display();
    }
}
