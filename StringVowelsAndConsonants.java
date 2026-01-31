public class StringVowelsAndConsonants {
    public static void main(String[] args) {
        String str = "Harish";
         str=str.toLowerCase();
         int vow=0;
         int cons=0;
         for(int i= 0;i<str.length();i++){
            char c=str.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')vow++;
            else cons++;

         }
         //if(str==)
         System.err.println(vow+" "+cons);


    }
    
}
