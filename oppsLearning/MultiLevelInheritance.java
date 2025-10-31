package oppsLearning;

class Food {
    private final String foodName;
    private final int foodPrice;
    private final int foodCapacity;

    public Food(String foodName, int foodPrice, int foodCapacity) {
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.foodCapacity = foodCapacity;
    }
    protected String getFoodName() {
        return foodName;
    }
    protected int getFoodPrice() {
        return foodPrice;
    }
    protected int getFoodCapacity() {
        return foodCapacity;
    }
    public void DisplayFood() {
        System.out.println("FOOD NAME :" + getFoodName());
        System.out.println("FOOD PRICE :" + getFoodPrice());
        System.out.println("FOOD CAPACITY :" + getFoodCapacity());
    }
}

class AnandhaBhavan extends Food {
    public AnandhaBhavan(String foodName, int foodPrice, int foodCapacity) {
        super(foodName, foodPrice, foodCapacity);
    }
    public void Display() {
        System.out.println("-------------- ANANDHA BHAVAN ---------------");
        DisplayFood();
    }
}

class SaravanaBhavan extends Food {
    public SaravanaBhavan(String foodName, int foodPrice, int foodCapacity) {
        super(foodName, foodPrice, foodCapacity);
    }
    public void Display() {
        System.out.println("-------------- SARAVANA BHAVAN ---------------");
        DisplayFood();
    }
}

class GeethamRestruant extends Food {
    public GeethamRestruant(String foodName, int foodPrice, int foodCapacity) {
        super(foodName, foodPrice, foodCapacity);
    }
    public void Display() {
        System.out.println("-------------- GEETHAM RESTRUANT ---------------");
        DisplayFood();
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Food fd = new Food("IDLE", 30, 4);
        fd.DisplayFood();
        System.out.println();

        AnandhaBhavan ab = new AnandhaBhavan("CHICKEN-BIRIYANI", 350, 3);
        ab.Display();
        System.out.println();

        SaravanaBhavan sb = new SaravanaBhavan("PONGAL", 50, 2);
        sb.Display();
        System.out.println();

        GeethamRestruant gr = new GeethamRestruant("MINI-MEALS", 170, 3);
        gr.Display();
    }
}
