public class ArraysMisiingElement {
    public static void main(String[] args) {
       int arr[]={1,2,3,4,6};
        // for(int i =0;i<arr.length;i++){
//             if(arr[i+1]-arr[i]==1){
//                 continue;

//             }
//             else {
//                 System.out.println(arr[i]+1);
//                 break;
//             }
//         }
int n=6;
int sum=n * (n + 1) / 2;
int arrsum=0;

for (int i = 0; i < arr.length; i++) {
    sum++;
    arrsum++;

    
}
int diff = arrsum-sum;
System.out.println(diff);
        
     }
    
 }


