public class StringDecode {
    public static void main(String[] args) {
        String s ="a3b5k2";
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<s.length();i+=2){
            char c = s.charAt(i);
            int count = s.charAt(i+1)-'0';
            for(int j = 0;j<count;j++){
                sb.append(s.charAt(i));
            }
        }
        System.err.println(sb.toString());
    }
    
}
