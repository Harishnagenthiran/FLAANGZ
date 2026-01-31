public class StringEncoding {
    public static void main(String[] args) {
        String s = "aaabbsshkkkkka";
        System.err.println(encode(s));
    }
    static String encode(String s){
        int count=1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
           // char c =s.charAt(i);
            if(i<s.length()-1 && s.charAt(i)==s.charAt(i+1))count++;
            else{
              sb.append(s.charAt(i));
              sb.append(count);
              count=1;
            }
        }
        return sb.toString();
      
    }
    
}
