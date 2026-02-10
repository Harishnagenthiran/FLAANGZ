public class TwoPointerMaxCard {
    public static void main(String[] args) {
        int arr[]={12,2,3,12,5,8,15,8,6};
        int k = 3;

    }
    static void cards(int arr[] , int k){
        int left =0;
        int right =0;
        int Maxsum =0;
      for(int i =0;i<=k-1;i++){
        left+=arr[i];
        Maxsum=left;
      }
      int rightIndex=arr.length-1;
      for(int i =k-1;i<=0;i--){
        left-=arr[i];
        right+=rightIndex;
        rightIndex--;
      }
      Maxsum = Math.max(Maxsum, left+right);


}
}
