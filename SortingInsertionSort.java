
public class SortingInsertionSort {
    public static void main(String[] args) {
        int arr[]={4,5,2,1,7,7,0};
        insertion(arr);
        for(int arr1:arr){
            System.out.print(arr1);
        }

    }
    static void insertion(int arr[]){
        for(int i =0;i<arr.length;i++){
            int key = arr[i];
            int j = i-1;
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }


    }

    
}
