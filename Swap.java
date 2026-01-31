public class Swap {
    public static void main(String[] args) {
        int a = 100;
        int b = 10;
        int temp = a;
         a =b;
         b= temp;
         System.err.println(a+" "+b);

    }
    
}
//without temp variable
//int a = 5, b = 10;

//a = a ^ b; // XOR
//b = a ^ b; // //
//a = a ^ b; // 

//System.out.println("a = " + a + ", b = " + b);



//another method
//a = a+b;
//b=a-b;
//a=a-b;