public class StringSlidingWindowPermutation {
    public static void main(String[] args) {
        String s1="ab";
        String s2 = "eibaooo";
        boolean b = Permutation(s1, s2);  
        if(b==true)System.out.println("permutation");
        else System.out.println("Not found");
    }
    static boolean Permutation(String s1,String s2){
        int freq1[]=new int[26];
        int freq2[]=new int[26];
       for (int i = 0; i < s1.length(); i++) {
           freq1[s1.charAt(i) - 'a']++;
       }

        int left=0;
        for(int right =0;right<s2.length();right++){
            freq2[s2.charAt(right)-'a']++;

            if(right - left+1 > s1.length()){
                freq2[s2.charAt(left)-'a']--;
                left++;
            }
            if(right-left+1==s1.length()){
                if(issame(freq1,freq2))return true;
            }
        }return false;
    }
    static boolean issame (int freq1[],int freq2[]){
        for(int i =0;i<freq2.length;i++){
            if(freq1[i]!=freq2[i])return false;
        }
        return true;
    }
    
}
