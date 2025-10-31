package oppsLearning;

class calc{
    private final double num1;
    private final double num2;
    public calc(int num1,int num2){
        this.num1 = num1;
        this.num2 = num2;
    }
    public calc (double num1,double num2){
        this.num1 = num1;
        this.num2= num2;
    }
    public calc(char num1, char num2){
        this.num1=num1;
        this.num2=num2;
    }
    public double getSum(){
        return num1+num2;
    }
}
public class Polymorphism {
    public static void main(String[] args) {

        calc calc = new calc(23,24);
        System.out.println(" Addition Of Two Integer : "+calc.getSum());

        calc calc1 = new calc(233.23,233.45);
        System.out.println(" Addition Of Two Double : "+ calc1.getSum());

        calc calc3 = new calc('A','B');
        System.out.println(" Addition Of Two Charter :"+calc3.getSum());

    }
}
