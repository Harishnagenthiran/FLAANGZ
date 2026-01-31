public class StringPallindrome {
    public static void main(String[] args) {
    String str = "HeeH";
    String rev="";
    for(int i =str.length()-1;i>=0;i--){
        rev=rev+str.charAt(i);
}
if(str.equals(rev)){
    System.err.println("Pallindrome");
}
else{
    System.err.println("Not Pallindrome");
}
    
}
}