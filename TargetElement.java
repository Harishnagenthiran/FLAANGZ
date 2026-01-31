import java.util.*;
public class TargetElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int size = sc.nextInt();
        int arr[] = new int[size];
        boolean is = false;
        for(int i =0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        for(int k =0;k<arr.length;k++){
            for(int j =k+1;j<arr.length;j++){
                if(arr[k]+arr[j]==target){
                    is = true;
                    System.err.println(arr[k] +" "+arr[j]);
                    break;
                }
                //System.err.println(arr[k] +" "+arr[j]);

            }
           if(is) break;
        }
         if(!is) {
                    System.err.println("Not found");
                }


        }
    
        
    }
    
