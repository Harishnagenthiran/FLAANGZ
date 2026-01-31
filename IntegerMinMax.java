public class IntegerMinMax {
    public static void main(String[] args) {
        int arr[]={1000,2323,3223,1,332};
        int min = arr[0];
        int max =arr[0];
        for(int i = 0;i<arr.length;i++){
            if(max<arr[i])max = arr[i];
            if(min>arr[i])min =arr[i];
        }
        System.err.println(min+" "+max);
    }
    
}
