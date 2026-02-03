public class TwoPointerSumOfArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int left = 0;      
        int right=arr.length-1;
        int sum = 0;
        while(right>=left){
            if(right == left)sum+=arr[left];
            else{
                sum+=arr[right]+arr[left];
            }
            left++;
            right--;
        }
    
    System.out.println(sum);
    }
    
}
