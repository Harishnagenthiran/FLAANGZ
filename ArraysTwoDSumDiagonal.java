public class ArraysTwoDSumDiagonal {
    public static void main(String[] args) {
        int arr [][] = {{1,2,3},{4,5,6},{7,8,9}};
        int primaryDiagonalSum = 0;
        int secondaryDiagonalSum = 0;
        
        for(int i =0;i<arr.length;i++){
            primaryDiagonalSum += arr[i][i];
            secondaryDiagonalSum += arr[i][arr.length - 1 - i];
        }
        
        System.out.println("Primary Diagonal Sum: " + primaryDiagonalSum);
        System.out.println("Secondary Diagonal Sum: " + secondaryDiagonalSum);
    }
    
}
