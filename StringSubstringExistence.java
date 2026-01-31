public class StringSubstringExistence {
    public static void main(String[] args) {
        String s = "Hello world";
        String sb ="World";
        String arr[]=s.split(" ");
        boolean flag = false;
        for(String subarr :arr){
            if(subarr.contains(sb)){
                flag=true;
                 break;
            }
            else flag = false;
        }
        if(flag)System.err.println("subs found");
        else System.err.println("Not found");
    }
    
}
