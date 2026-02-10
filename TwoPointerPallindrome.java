public class TwoPointerPallindrome {
    public static void main(String[] args) {
        String str ="hariirah";
        char ch[]=str.toCharArray();
        int left =0;
        int right = ch.length-1;
        boolean b = true;
        
        while(right>left){
            if(ch[right]!=ch[left]){
                b =false;
                break;
            }
            left++;
            right--;
        }
        if(b) System.out.println("Pallindrome");
        else System.out.println("Not a pallindrome ");
    }
    
}
