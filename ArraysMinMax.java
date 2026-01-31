public class ArraysMinMax {
    public static void main(String[] args) {
        int arr[]   = {34, 12, 5, 67, 23, 89, 2};
        int min = arr[0];
        int max = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] < min) {
                min = arr[i];
            }
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }

}