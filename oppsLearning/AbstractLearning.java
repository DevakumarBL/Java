package oppsLearning;

abstract class laptop{
    abstract void turnOn();
    abstract void turnOff();
}
 class Hp extends laptop{
    @Override
    public void turnOn(){
        System.out.println(" Hp laptop power ON...");
    }
    @Override
    public void turnOff(){
        System.out.println(" Hp laptop power Off...");
    }
}
class dell extends laptop{
    @Override
    public void turnOn(){
        System.out.println("Dell Laptop Is Ready To TurnOn ");
    }
    @Override
    public void turnOff(){
        System.out.println("Dell Laptop Is Ready To ShutDown ");
    }

}
public class AbstractLearning {
    public static void main(String[] args) {
        Hp obj1 = new Hp();
        obj1.turnOn();
        obj1.turnOff();
        System.out.println();

        dell obj2 = new dell();
        obj2.turnOn();
        obj2.turnOff();

    }
}