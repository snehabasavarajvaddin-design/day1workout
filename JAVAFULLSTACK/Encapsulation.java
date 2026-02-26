class Bank{
    private int balance;
    public int getBalance(){
        System.out.println(balance);
    }
    public void setBalanace(int balance){
        this.balance = balance;
    }
}
class Encapsulation{
    public static void main(String[] args){
        Bank b1 = new Bank();
        b1.setBalanace(100);
        Bank b2 = new Bank();
        b2.setBalance(1000);

        b2.getBalance();
        
        b1.getBalance();
    }
}