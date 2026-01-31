import java.util.Arrays;

public class ArraysTwoDMultiplication {
    public static void main(String args[]){
        int arr1[][]={{1,2},{3,4},{5,6}};
        int arr2[][]={{1,2,3},{4,5,6},{7,8,9}};
        int arr3[][]=new int[arr1.length][arr2.length];
        for(int i =0;i<arr1.length;i++){
            for(int j =0;j<arr1[0].length;j++){
                arr3[i][j]+=arr1[i][j]*arr2[j][i];

            }

        }
        for(int r[]:arr3)
        System.out.println(Arrays.toString(r));



    }

    
}
