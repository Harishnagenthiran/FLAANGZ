import java.util.*;
public class BinaraySearch {
    public static void main(String[] args) {
        int arr[]={12,332,3122,11,1212,0,22,3};
        Arrays.sort(arr);
        int target = 1212;
        int res = binarySearch(arr,target);
        if(res!=-1)System.out.println("Element found");
        else System.err.println("Element not found");
    }
    

static int binarySearch(int arr[],int target){
    int left = 0;
    int right = arr.length-1;
    while(left<=right){
     int mid = left+(right - left)/2;
    
    if(arr[mid] == target)return mid;
    else if(arr[mid]<target)left=mid+1;
    else if (arr[mid]>target)right=mid-1;
    //return -1;

}return -1;
}
}