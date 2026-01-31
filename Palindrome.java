public class Palindrome {
    public static void main(String[] args) {
        int n = 121;
        int ans = 0;
        int original = n;
        while(n!=0){
            int last = n%10;
            ans = ans*10 + last;
            n = n/10;
        }
        if(ans == original){
            System.err.println("It is pallindrome");
        }
        else{
            System.err.println("Not a pallindrome");
        }

    }
    
}
