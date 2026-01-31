public class TwoPointerConstantWindow {
    public static void main(String[] args) { 
    int arr[]={1,2,3,5,7,3,4,1};
    int k =3;
    int windowSum=0;
    for(int i=0;i<k;i++){
        windowSum+=arr[i];
    }
    int MaxWindow = windowSum;
    for(int i =k;i<arr.length;i++){
        windowSum=windowSum+arr[i]-arr[i-k];
        MaxWindow=Math.max(windowSum, MaxWindow);
    }
    System.err.println(MaxWindow);
    
}
}
// sliding window