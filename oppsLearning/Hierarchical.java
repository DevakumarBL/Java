package oppsLearning;

class BankAcc{
    private final String accHolderName;
    private final int accNo;
    private final int balAmt;

    public BankAcc(String accHolderName,int accNo,int balAmt) {
        this.accHolderName = accHolderName;
        this.accNo = accNo;
        this.balAmt = balAmt;
    }

    public String getAccHolderName() {
        return accHolderName;
    }

    public int getAccNo() {
        return accNo;
    }

    public int getBalAmt() {
        return balAmt;
    }

    public void DisplayBank(){
        System.out.println("Bank Holder Name : "+getAccHolderName());
        System.out.println("Bank Account Number :"+getAccNo());
        System.out.println("Bank Balance Amount :"+getBalAmt());
    }
}
class SavingsAcc extends BankAcc{
    private final int rate;
    public SavingsAcc(String accHolderName,int accNo,int balAmt,int rate){
        super(accHolderName,accNo,balAmt);
        this.rate = rate;
    }
    public int interest(){
        return (getBalAmt()*rate/100);
    }
    public void DisplaySA(){
        DisplayBank();
        System.out.println("Percentage of InterrestRate :"+rate);
        System.out.println("Interest Amount : "+interest());
        System.out.println("Current Balance :"+(getBalAmt()+interest()));
    }
}
class CurrentAcc extends BankAcc{
    private final int minimumAmt;

    public CurrentAcc(String accHolderName, int accNo, int balAmt, int minimumAmt) {
        super(accHolderName, accNo, balAmt);
        this. minimumAmt = minimumAmt;
    }
    public void DisplayCurAcc(){
        DisplayBank();
        System.out.println(" Minimum Amount : "+minimumAmt);
    }
}
public class Hierarchical {
    public static void main(String[] args) {
        BankAcc bankAcc = new BankAcc("DEVAKUMAR BL",6834,500000);
        bankAcc.DisplayBank();
        System.out.println();

        SavingsAcc SA = new SavingsAcc("ABISHEIK",3290,9000,5);
        SA.DisplaySA();
        System.out.println();

        CurrentAcc CA = new CurrentAcc("Rahul",1092,5000,4000);
        CA.DisplayCurAcc();
    }
}
