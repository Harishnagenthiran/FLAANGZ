public class TwoPointerCountOfArray {
    public static void main(String[] args) {

        String str = "Harish";
        char[] ch = str.toCharArray();

        int left = 0;
        int right = ch.length - 1;
        int count = 0;

        while (left <= right) {
            if (left == right) {
                count++;        // middle character
            } else {
                count += 2;     // left + right
            }
            left++;
            right--;
        }

        System.out.println(count);
    }
}
