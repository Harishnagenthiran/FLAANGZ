public class IntegerBinarySearch {
    public static void main(String[] args) {
        int tar = 20;
        int arr[]={10,2200,20,223,30};
        for(int i =0;i<arr.length;i++){
            if(arr[i]==tar) {
                System.out.println("Found");
                break;  
            }else System.err.println("not found");

        }
    }
}
