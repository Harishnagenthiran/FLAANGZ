public class ArraysTwoDSymmetric {
  //  public class SymmetricMatrix {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {2, 4, 5},
            {3, 5, 6}
        };
        boolean is=true;

        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                if(matrix[i][j]!=matrix[j][i]){
                    is = false;
                }
                else is=true;

            }
        }
        if(is=true)System.out.println("is Symmentric");
        else System.out.println("not a Symmetric");

   
    }
}

    

