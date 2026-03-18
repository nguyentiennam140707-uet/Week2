public class NumberWrapper {
    private int n;
    
    public NumberWrapper(int n){
        this.n = n;
    }

    public int getN(){
        return n;
    }
    public void setN(int n){
        this.n = n;
    }
    public static void swap(NumberWrapper a, NumberWrapper b){
        NumberWrapper temp = a;
        a = b;
        b = temp;
    }

    public static void main(String[] args){
        NumberWrapper n1 = new NumberWrapper(5);
        NumberWrapper n2 = new NumberWrapper(10);

        swap(n1, n2);
    
        System.out.println("n1 =  " + n1.getN());
        System.out.println("n2 =  " + n2.getN());
    }
}
