import java.util.Arrays;

public class SortingSelectionSort {
    public static void main(String[] args) {
        int arr[] = {1,5,4,0,10,20};
       int n = arr.length;
        for(int i =0;i<n-1;i++){
            int min = i;
        for(int j =i+1;j<n;j++){
            if(arr[j]<arr[min]){
                min = j;
            }
        }
        if(min!=i){
            int temp = arr[i];
            arr[i]=arr[min];
            arr[min]=temp;

        }
    }
    System.out.println(Arrays.toString(arr));
    }
    
}
