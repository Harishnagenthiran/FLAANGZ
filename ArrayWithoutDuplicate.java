//import java.util.Collection;
import java.util.HashSet;
import java.util.Set; 
public class ArrayWithoutDuplicate {
    public static void main(String[] args) {
        int arr[]={111,11,2,333,3,4,5,5,333,11,2};
        Set <Integer> hs = new HashSet<Integer>();
        for(int r:arr){
            hs.add(r);

        }
        System.err.println(hs);
        

    }
    
}
