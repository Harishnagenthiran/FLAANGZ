
import java.util.Arrays;

public class SearchBinary {
    public static void main(String[] args) {
        int target = 200039;
        int arr[]={12,11,50,80,100,200039,3939932,9339399};
        Arrays.sort(arr);
        int l =0;
        int r = arr.length-1;
        int mid = 0;
        while(l<=r){
            mid = l+((r-l)/2);
            if(arr[mid] == target){
            System.err.println("Element found");
            break;
            }
            else if(arr[mid]>target)r = mid -1;
            else if(arr[mid]<target)l=mid+1;

        }
        
    }
    
}
