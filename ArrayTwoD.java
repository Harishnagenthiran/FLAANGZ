import java.util.*;
public class ArrayTwoD {
    public static void main(String[] args) {
        int size = 3;
        int arr [][]= new int [size][size];
       // int size = 3;
        Scanner sc =new Scanner(System.in);
        for(int i = 0;i<size;i++){
            for(int j =0;j<size;j++){
            arr[i][j]=sc.nextInt();
            }
        }
        for(int i =0;i<size;i++){
            for(int j =0;j<size;j++){
                System.err.print(arr[i][j]);
            }
            System.err.println("");
        }
        
    }
    
}
