public class TwoPintersLongestSubArray {
    public static void main(String[] args) {
        int arr[]={11,2,4,5,9,3,8,1};
        int k = 14;
        int l =0;
        int Maxsum =0;
        int sum =0;
        for(int r=0;r<arr.length;r++){
            sum +=arr[r];
            while(sum>k){
                sum-=arr[l];
                l++;
            }
             Maxsum = Math.max(Maxsum, r-l+1);

        }   
        System.err.println(Maxsum);
}
}