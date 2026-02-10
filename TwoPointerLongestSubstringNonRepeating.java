
//mport java.util.Collection;
import java.util.HashSet;

public class TwoPointerLongestSubstringNonRepeating {
    public static void main(String[] args) {
        String s ="absdabasd";
        String op = Res(s);
        System.out.println(op);       
    }
    static String Res(String s){
         HashSet<Character> set =  new HashSet<>();
         int left =0;
         int maxSum =0;
         int startIndex = 0;
         for(int i=0;i<s.length();i++){
         while(set.contains(s.charAt(i))){
            set.remove(s.charAt(left));
            left++;
        }
        set.add(s.charAt(i));
        if(i - left +1>maxSum){
            maxSum=i-left+1;
            startIndex=left;
        }
    }
 return s.substring(startIndex, startIndex + maxSum);
}  
}
