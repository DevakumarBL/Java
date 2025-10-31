package oppsLearning;

interface Electronic{
     void Mobile();
     void Desktop();
}
interface Shopping{
    void MensCloths();
    void WomenCloths();
}
class Brand implements Electronic,Shopping{
    @Override
    public void Mobile(){
        System.out.println(" buying Iphone16 pro ");
    }
    @Override
    public void Desktop(){
        System.out.println(" buying ASUS desktop ");
    }
    @Override
    public void MensCloths(){
        System.out.println(" buying shirt and pant ");
    }
    @Override
    public void WomenCloths() {
        System.out.println(" buying t-shirts ");
    }
}
public class InterfaceLearning {
    public static void main(String[] args) {
        Brand obj = new Brand();
        obj.Mobile();
        obj.Desktop();
        obj.MensCloths();
        obj.WomenCloths();
    }
}
