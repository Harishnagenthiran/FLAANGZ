import java.util.*;

public class StringPangram {
    public static void main(String[] args) {
        String res = "absbuhjdujuidhbuaiduoihduohdeaadeujbufodlkwsmwqwertyuiopasdfghjklzxcvbnm";
        res = res.toLowerCase();

        Set<Character> set = new HashSet<>();

        for (char c : res.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                set.add(c);
            }
        }

        System.out.println(set.size() == 26 ? "Pangram" : "Not a Pangram");
    }
}
