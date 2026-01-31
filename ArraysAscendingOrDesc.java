public class ArraysAscendingOrDesc {
    public static void main(String[] args) {

        int[] arr = {11, 3223, 42342, 425};

        boolean ascending = true;
        boolean descending = true;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                ascending = false;
            }
            if (arr[i] < arr[i + 1]) {
                descending = false;
            }
        }

        if (ascending) {
            System.out.println("Array is in Ascending order");
        } else if (descending) {
            System.out.println("Array is in Descending order");
        } else {
            System.out.println("Array is NOT sorted");
        }
    }
}
