import java.util.Arrays;

public class ArraysMergeSort {
    public static void main(String[] args) {
        int arr1[]={1,2,3};
        int arr2[]={3,4,5};
        int merge[]=new int[arr1.length+arr2.length];
        int pt = 0;
        for(int i =0;i<arr1.length;i++)merge[pt++]=arr1[i];
        for(int j = 0;j<arr2.length;j++)merge[pt++]=arr2[j];
        System.out.println(Arrays.toString(merge)); // to print in arr format
        for(int s:merge){
            System.err.println(s+" "); //to print only elements

        }

    }
    
}
