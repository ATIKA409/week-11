interface Account1{
    void deposit(int amount);
    void withdraw(int amount);
   static void aboutbank1(){
        System.out.println("abc");
    }
}
class Savings1 implements Account1{
    @Override
    public void deposit(int amount) {
        System.out.println("this is your amount to be deposit in saving" + amount);
    }
    public void withdraw(int amount){
        System.out.println("this is your amount to be withdraw" + amount);
    }
}
class Current1 implements Account1{
    public void deposit(int amount){
        System.out.println("this is your amount to be deposit in current" + amount);
    }
    public void withdraw(int amount){
        System.out.println("this is your amount to be withdraw in current" + amount);
    }
}
public class main1{
    public static void main(String[] args) {
        Account1.aboutbank1();
        Savings1 s=new Savings1();
        s.deposit(1400);
        s.withdraw(1000);
        Current1 c=new Current1();
        c.deposit(1000);
        c.withdraw(1200);
    }
}