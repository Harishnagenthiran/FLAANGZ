public class StringFirstOccurence {
    public static void main(String[] args) {
        String s="harish";
        int freq[]=new int[26];
        for(int i =0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        for (int i = 0; i < 26; i++) {
              if(freq[i]>0){
               System.err.println((freq[i]));

        }
            
        }
       // System.err.println(firstOccur(s));
    }

}
