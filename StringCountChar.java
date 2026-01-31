public class StringCountChar {
    public static void main(String[] args) {
        String s =("nefunfnujif/''d?");
        int res = charCount(s);
        System.err.println(res);
    }
    static int charCount(String s){
        int count =0;
        for (int i = 0; i < s.length(); i++) {
            char c =s.charAt(i);
            if(c>='a'&&c<='z')count++;
            
        }
        return count;
    }    
}
