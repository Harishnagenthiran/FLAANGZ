public class ArraysTwoDSumOfRow {
    public static void main(String[] args) {
        int arr [][] = {{1,2,3},{4,5,6},{7,8,9}};
     
        for(int i =0;i<arr.length;i++){
           int row = 0;
            for(int j=0;j<arr.length;j++){
               row +=arr[i][j];
                   }
                   System.out.println(row);
                   
        }
        for(int j = 0;j<arr.length;j++){
            int col=0;
            for(int i = 0;i<arr.length;i++){
                col+=arr[i][j];
            }
             System.err.println(col);
        }
       
    }
    
}
