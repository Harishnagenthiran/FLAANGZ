public class IntegerRecursiveFactorial {

    static long recFac(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * recFac(n - 1);
    }

    public static void main(String[] args) {
        int n = 20;
        System.out.println(recFac(n));
    }
}
