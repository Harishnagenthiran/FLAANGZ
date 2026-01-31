
public class IntegerFactorial{
    public static void main(String[] args) {
        int n = 5;
        System.out.println(fact(n));
    }

    static int fact(int n) {
        int Fac = 1;
        for (int i = 1; i <= n; i++) {
            Fac *= i;
        }
        return Fac;
    }
}
