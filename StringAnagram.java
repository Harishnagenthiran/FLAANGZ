public class StringAnagram {
    public static void main(String[] args) {
        String s1 ="hai";
        String s2="iah";
        System.err.println(isAnagram(s1,s2));

    }
    static boolean isAnagram(String s1,String s2){
        if(s1.length() !=s2.length())return false;
        int freq []=new int[26];
        for (int i = 0; i < s1.length(); i++) freq[s1.charAt(i)-'a']++;    
        for (int i = 0 ;i <s2.length() ; i++)freq[s2.charAt(i)-97]--;
        for(int count:freq){
            if(count!=0)return false;
        }
            return true;
    }

    }

    

