public class ArraysFrequency{
    public static void main(String[] args) {
        int arr[]={1,12,33,344,1,11,12,12,11,1,12,22};
        int freq[]=new int[355];
        for(int nums:arr){
            freq[nums]++;
        }
        for(int i =0;i<freq.length;i++){
            if(freq[i]>0){
                System.out.println(i+" "+freq[i]);
            }
        }
    }
}