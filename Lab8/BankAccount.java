public class BankAccount {
//คลาสบัญชีธนาคาร
    private long balance ;//เก็บเงินหน่วยสตางค์
    //เมธอดฝากเงิน
    public synchronized void deposit(long amount){
        balance += amount ;

    }
    //เมธอดถอนเงิน
    public void withdraw(long amount){
        synchronized(this){
            if(balance>=amount)
            balance -= amount ;
        }
        
        
    }
    //เมธอดดุยอดเงิน
    public synchronized long getBalance(){
        return this.balance ;
    }
    
}
