class Book{
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null ||getClass() != obj.getClass()) return false;
        Book other = (Book) obj;

        return title.equals(other.title) && author.equals(other.author) && price == other.price;
    }
}

public class Main {
    public static void main(String[] args){
        Book b1 = new Book("Holmes", "Nam", 100);
        Book b2 = new Book("Holmes", "Nam", 100);

        System.out.println("So sanh ==");
        System.out.println(b1 == b2);

        System.out.println("So sanh equals");
        System.out.println(b1.equals(b2));
    }

}
