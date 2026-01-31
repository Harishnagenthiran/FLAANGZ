public class PointersSlidingWindow {
    public static void main(String[] args) {
        int arr[]= {1,1,2,3,4,4,4,7,8};
        int k = 2;

        int maxSum = 0;
        int windowSum = 0;
        int startIndex = 0;  // To store start of max sum window
        int endIndex = 0;    // To store end of max sum window

        // Calculate sum of first window
        //1
        for(int i = 0; i < k; i++){ //1 /1/2 - fails ends
            windowSum += arr[i];//0+1=1/1=2/2+1=3; iteration ends
        }
        maxSum = windowSum; //maxsum = 3;

        // Slide the window
        for (int i = k; i < arr.length; i++) { //2
            windowSum += arr[i];       // 3+arr[2]=9;
            windowSum -= arr[i - k];   // 9-arr[2-2] 9-arr[0] =6/

            if(windowSum > maxSum){    // true/
                maxSum = windowSum;//max=6
                startIndex = i - k + 1;//2-2+1;
                endIndex = i;//2
            }
        }

        System.out.println("Max Sum: " + maxSum);
        System.out.println("Start Index: " + startIndex);
        System.out.println("End Index: " + endIndex);

        // Optional: print the subarray itself
        System.out.print("Subarray: [");
        for(int i = startIndex; i <= endIndex; i++){
            System.out.print(arr[i]);
            if(i < endIndex) System.out.print(", ");
        }
        System.out.println("]");
    }
}
