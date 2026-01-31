public class StringValidEmail {
    public static void main(String[] args) {
        String s = "harish55494@gmail.com";
        System.err.println(email(s));
}
static boolean email(String s){
if(s==null)return false;
String regex="^[A-Za-z0-9._-]+@[A-Za-z0-9.-]+$";
return s.matches(regex);
//return false;
}
//return false;
}
