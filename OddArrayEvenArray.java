import java.util.*;
class OddArrayEvenArray{
    public static void main(String[] args) {
        int arr []={11,2,33,34,100,8};
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();
        for(int i =0;i<arr.length;i++){
            if(i%2!=0){
                odd.add(arr[i]);
            }
            else{
                even.add(arr[i]);
            }
        }
        Collections.sort(odd,Collections.reverseOrder());
        Collections.sort(even);
       


    }
}