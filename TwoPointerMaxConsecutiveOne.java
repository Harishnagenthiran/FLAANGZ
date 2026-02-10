public class TwoPointerMaxConsecutiveOne {
    public static void main(String[] args) {
        int arr[] ={1,1,1,0,1,1,0,0,0,1,1};
        int k =2;
        System.out.println(Hi(arr,k));

    }
    static int Hi(int arr[],int k){
        int left =0;
        int zeros = 0;
        int MaxLen=0;
        for(int right=0;right<arr.length;right++){
            if(arr[right]==0){
                zeros++;
            }
            while(zeros>k){
                if(arr[left]==0){
                     zeros--;
                }
                left++;
            }
             MaxLen=Math.max(MaxLen, right-left+1);

        }
        return MaxLen;

    }
    
}
