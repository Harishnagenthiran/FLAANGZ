import java.util.*; 
public class SortArrayByIndex {
    
    public static void main(String[] args) {
        
        int arr[]={2,1 ,4,3,0,9,5,8,7,16};
        List<Integer>od=new ArrayList<>();
        List<Integer>ev=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                od.add(arr[i]);

            }
            else{
                ev.add(arr[i]);
            }
            //System.err.println(od+" "+ev);
            Collections.sort(od,Collections.reverseOrder());
            Collections.sort(ev);
        }
        


    }
}
