import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RomanToInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int res = 0;

        Map<Character, Integer> s = new HashMap<>();
        s.put('I', 1);
        s.put('V', 5);
        s.put('X', 10);
        s.put('L', 50);
        s.put('C', 100);
        s.put('D', 500);
        s.put('M', 1000); // FIXED

        for (int i = 0; i < str.length() - 1; i++) {
            int curr = s.get(str.charAt(i));
            int next = s.get(str.charAt(i + 1));

            if (curr < next) {
                res -= curr;
            } else {
                res += curr;
            }
        }

      
        res += s.get(str.charAt(str.length() - 1));

        System.out.println(res); 
        //sc.close();
    }
}
