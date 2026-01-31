import java.util.*;
public class RecurrenceByMap {
    public static void main(String[] args) {
        int arr[]={1,1,2,2,3,3,3,4,1,1,5};
        Map<Integer,Integer> m =new HashMap<>();
        for(int i :arr)
       m.put(i,m.getOrDefault(i,0)+1);
        System.err.println(m);
    }
    
}
