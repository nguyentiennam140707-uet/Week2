import java.util.Scanner;

class Product{
    private String name;
    private double price;
    private int quantity;
    private double discount;

    private static double taxRate = 0.1;
    private static double totalRevenue = 0;
    public Product(String name, double price, int quantity, double discount){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }

    public static void updateTaxRate(double newRate){
        taxRate = newRate;
    }
    public double calculateFinalPrice(){
        double finalPrice = (price - discount) * (1 + taxRate);
        return finalPrice;
    }
    public void updateDiscount(double newDiscount){
        discount = newDiscount;
    }
    public void sell(int amount){
        if (amount > quantity){
            System.err.println("Khong du hang trong kho");
        }
        else{
            quantity -= amount;
            totalRevenue += (amount * calculateFinalPrice());
            System.out.println("Thanh cong");
        }   
    }
    public static double getTotalRevenue(){
        return totalRevenue;
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        double price1 = sc.nextDouble();
        int quantity1 = sc.nextInt();
        double discount1 = sc.nextDouble();
        sc.nextLine();

        Product p1 = new Product(name1, price1, quantity1, discount1);

        String name2 = sc.nextLine();
        double price2 = sc.nextDouble();
        int quantity2 = sc.nextInt();
        double discount2 = sc.nextDouble();

        Product p2 = new Product(name2, price2, quantity2, discount2);

        int buy1 = sc.nextInt();
        int buy2 = sc.nextInt();

        p1.sell(buy1);
        p2.sell(buy2);

        System.out.println("Gia cuoi p1: " + p1.calculateFinalPrice());
        System.out.println("Gia cuoi p2: " + p2.calculateFinalPrice());

        Product.updateTaxRate(0.08);
        System.out.println("Gia cuoi p1 sau khi giam VAT: " + p1.calculateFinalPrice());
        System.out.println("Gia cuoi p2 sau khi giam VAT: " + p2.calculateFinalPrice());

        p1.updateDiscount(10);
        System.out.println("Gia cuoi p1 sau khi giam gia: " + p1.calculateFinalPrice());
        System.out.println("Gia cuoi p2 sau khi giam gia: " + p2.calculateFinalPrice());

        System.out.println("Tong doanh thu: " + Product.getTotalRevenue());
    }
    
}
