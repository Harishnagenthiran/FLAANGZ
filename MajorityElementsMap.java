import java.util.HashMap;
import java.util.Map;

public class MajorityElementsMap {
    class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int i :nums){
            m.put(i,m.getOrDefault(i,0)+1);

        }
        int max=0;
        int maxy=0;
        for(int i :m.keySet()){
            if(m.get(i)>max){
                max=m.get(i);
                maxy=i;
            }

        }
        return maxy;

    }
}
    
}
