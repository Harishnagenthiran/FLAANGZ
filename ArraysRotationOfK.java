public class ArraysRotationOfK {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int k = 13;
       int n = arr.length;
        if(k>n) k=k%n;
        rotation(arr,0,n-1);
        rotation(arr,0,k-1);
        rotation(arr,k,n-1);
        for(int i:arr)System.out.print(i);     
    }
    static void rotation(int arr[],int l,int r){
        while(l<r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        l++;
        r--;
        }

    }
    
}
