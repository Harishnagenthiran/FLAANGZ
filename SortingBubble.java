import java.util.Arrays;

public class SortingBubble {
    public static void main(String[] args) {
        int arr[]={9,5,6,7,2,1};
        for(int i =0;i<arr.length-1;i++){
            for(int j =0;j<arr.length-1-i;j++){//see diary to remember y length-1-i
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
