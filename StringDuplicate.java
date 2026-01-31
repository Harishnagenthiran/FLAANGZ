import java.util.LinkedHashSet;
import java.util.Set;

public class StringDuplicate {
    public static void main(String[] args) {
        String str = "Haaaarriiiissshhh";

        Set<Character> set = new LinkedHashSet<>();

        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }

       StringBuilder sb = new StringBuilder();
             for (char c : set) {
               sb.append(c);
                 }
           System.out.println(sb.toString());

    }
}
