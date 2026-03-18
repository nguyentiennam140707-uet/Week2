public class Student {
    private String id;
    private double gpa;
    private String name;
    private String email;

    public Student() {

    }

    public Student(String id, String name){
        this.id = id;
        this.name = name;
    }

    public Student(String id, String name, String email, double gpa){
        this.id = id;
        this.name = name;
        this.email = email;
        setGpa(gpa);
    }    

    public void setId(String id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setGpa(double gpa){
        if (gpa < 0 || gpa > 4.0) {
            System.out.println("gpa khong hop le");
            return;
        }
        else{
            this.gpa = gpa;
        }
    }
    public void infordisplay(){
        System.out.println("Ten cua sinh vien: " + name);
        System.out.println("Email cua sinh vien: " + email);
        System.out.println("gpa cua sinh vien: " + gpa);
        System.out.println("Id cua sinh vien: " + id);
        System.out.println();
    }
    public static void main(String[] args) {
        Student sv1 = new Student();
        sv1.setName("Nam1");
        sv1.setId("25020282");
        sv1.setEmail("nam@gmail.com");
        sv1.setGpa(3.8);

        Student sv2 = new Student("25020282", "Nam2");
        sv2.setGpa(3.8);
        sv2.setEmail("nam@gmail.com");

        Student sv3 = new Student("25020282", "Nam3", "nam@gmail.com", 3.8);

        Student sv4 = new Student("25020282", "Nam4", "nam@gmail.com", 0.0);

        sv1.infordisplay();
        sv2.infordisplay();
        sv3.infordisplay();
        sv4.setGpa(-1);
        sv4.infordisplay();
    }  
}
