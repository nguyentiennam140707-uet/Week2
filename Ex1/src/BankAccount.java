public class BankAccount {
    private String accountNumber;
    private double balance;
    private String ownerName;

    public BankAccount(String accountNumber, String ownerName){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0; 
    }

    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;

        if (balance < 0){
            System.out.println("So du khong hop le");
            this.balance = 0;
        }
        else{
            this.balance = balance;
        }
    }

    public void deposit(double amount){
        if (amount <= 0){
            System.out.println("So tien nap vao phai > 0");
            return;
        }
        else{
            balance += amount;
            System.out.println("Ban da rut thanh cong: " + amount);
        } 
    }
    public boolean withdraw(double amount){
        if (amount <= 0){
            System.out.println("So tien can rut phai > 0");
            return false;
        }

        if (amount > balance){
            System.out.println("So tien can rut phai <= so du trong tai khoan");
            return false;
        }
        else{
            balance -= amount;
            System.out.println("Ban da rut thanh cong: " + amount);
            return true;
        }
    }
    public double getBalance(){
        return balance;
    }
    public static void main(String[] args){
        BankAccount account = new BankAccount("0981577738", "Nam", 5000);
        System.out.println("So du ban dau: " + account.getBalance());
        account.deposit(-500);
        System.out.println("So du sau khi nap tien: " + account.getBalance());
        account.withdraw(5100);
        System.out.println("So du sau khi rut tien: " + account.getBalance());
        account.withdraw(4000);
        System.out.println("So du sau khi rut tien hop le: " + account.getBalance());
    }
}