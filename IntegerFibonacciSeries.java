public class IntegerFibonacciSeries {
    public static void main(String[] args) {
        int n = 5;
        int a =0;
        int b = 1;
        for(int i = 0;i<= n;i++){
            System.err.println(a+"");
            int next = a+b;
            a=b;
            b=next;
        }
    
    }
    
}
