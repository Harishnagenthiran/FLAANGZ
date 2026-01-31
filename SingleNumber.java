public class SingleNumber {
    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 3, 3};
        
        for (int i = 0; i < arr.length; i++) {
            boolean isSingle = true;
            
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isSingle = false;
                    break;
                }
            }
            
            if (isSingle) {
                System.out.println(arr[i]);  // prints 2
                break;
            }
        }
    }
}
