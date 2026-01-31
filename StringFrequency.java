import java.util.*;
public class StringFrequency {
    public static void main(String[] args) {
        String str = "hasrrraaishs";//h-2, a-3, s-3, r-3, i-1
        Map<Character,Integer> m  = new HashMap<>();
        for(int i =0;i<str.length();i++){
            char c = str.charAt(i);
            m.put(c, m.getOrDefault(c, 0)+1);                                                                                                                                                                  
        }
        System.err.println(m);


    }
    
}
