class Transaction{
    private final String transactionld;
    private final double amount;
    private final String timestamp;
    public Transaction(String transactionld, double amount, String timestamp){
        this.transactionld = transactionld;
        this.amount = amount;
        this.timestamp = timestamp;
    }
    public String getTransactionld(){
        return transactionld;
    }
    public double getAmount(){
        return amount;
    }
    public String getTimestamp(){
        return timestamp;
    }
}
class Account{
    private String accountld;
    private double balance;
    private Transaction[] history;
    private int count = 0;
    public Account(String accountld, double balance){
        this.accountld = accountld;
        this.balance = balance;
        history = new Transaction[10];
    }
    public void addTransaction(Transaction t){
        history[count++] = t;
    }

    public Transaction[] getHistory(){
        Transaction[] copy = new Transaction[count];
        for(int i = 0; i < count; i++){
            copy[i] = history[i];
        }
        return copy;
    }
}
public class Main {
    public static void main(String[] args){
        Account acc = new Account("Nam", 1000);
        acc.addTransaction(new Transaction("T01",100, "10" ));

        Transaction[] history = acc.getHistory();

        history[0] = null;

        Transaction[] real = acc.getHistory();
        for(Transaction t : real){
            System.out.println(t.getTransactionld() + " " + t.getAmount());
        }
    }
    
}
