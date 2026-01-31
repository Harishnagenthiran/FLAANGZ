public class StringSentenceReverse {
    public static void main(String[] args) {
        String s ="Hi...Its Harish";
        String a="";
        for(int i=s.length()-1;i>=0;i--){
            char c = s.charAt(i);
            a = a+c;
        }

        System.err.println(a);
    }
   
    }

