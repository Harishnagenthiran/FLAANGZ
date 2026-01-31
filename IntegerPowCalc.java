public class IntegerPowCalc {
    public static void main(String[] args) {
        int n = 20;
        int pov =5;
        int res =1;
        for(int i = 1;i<=pov;i++){
            res*=n;
        } 
        System.err.println(res);
        System.err.println(Math.pow(20, 5));
    }
    
}
