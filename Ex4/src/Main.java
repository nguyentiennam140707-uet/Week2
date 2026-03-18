class myDate{
    int day;
    int month;
    int year;

    public myDate(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }
}
class Employee{
    String name;
    myDate birthday;
    public Employee(String name, myDate birthday){
        this.name = name;
        this.birthday = birthday;
    }

    public Employee(Employee other){
        this.name = other.name;
        this.birthday = new myDate(other.birthday.day, other.birthday.month, other.birthday.year);
    }
}
public class Main {
    public static void main(String[] args){
        myDate d1 = new myDate(14, 7, 2007);
        Employee e1 = new Employee("Nam", d1);
        Employee e2 = new Employee(e1);

        e1.birthday.day = 2;
        e1.birthday.month = 10;
        e1.birthday.year = 2007;

        System.out.println("Ngay sinh, thang sinh, nam sinh: " + e2.birthday.day + ", " + e2.birthday.month + ", " + e2.birthday.year);

    }
    
    
}
