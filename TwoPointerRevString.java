 class TwoPointerRevString {
    public static void main(String[] args) {
        String str  = "Harish";
        char ch[] = str.toCharArray();
        int left =0;
        int right = ch.length-1;
        while(right>left){
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        String rev = new String(ch);
        System.err.println(rev);
    }
    
}
