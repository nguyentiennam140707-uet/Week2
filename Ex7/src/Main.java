class Product{
    private String id;
    private String name;
    private int price;
    public Product(String id, String name, int price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String getName(){
        return name;
    }
    public void setPrice(int price){
        this.price = price;
    }
    public int getPrice(){
        return price;
    }
    public String getId(){
        return id;
    }

}
class Inventory{
    private Product[] items;
    public Inventory(Product[] initialItems){
        items = new Product[initialItems.length];
        for(int i = 0; i < initialItems.length; i++){
            Product p = initialItems[i];
            items[i] = new Product(p.getId(), p.getName(), p.getPrice());
        }
    }
    public void DisplayItems(){
        for(Product p : items){
            System.out.println(p.getName() + " " + p.getPrice());
        }
    }
}

public class Main {
    public static void main(String[] args){
        Product[] arr = new Product[2];

        arr[0] = new Product("T01", "Laptop" , 1000);
        arr[1] = new Product("T02", "Tablet", 500);

        Inventory kho = new Inventory(arr);

        arr[0].setPrice(5000);

        kho.DisplayItems();
    }
    
}
