public class DiagonalSumOfMatrix {

    public static void diagonalSum(int matrix[][]){
        int sum=0;

        //Brute force approach
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         //primary diagonal
        //         if(i==j){
        //             sum=sum+matrix[i][j];
        //         }
        //         //secondary diagonal
        //         if(i+j==matrix.length-1){
        //             sum=sum+matrix[i][j];
        //         }
        //     }
        // }
        // System.out.println("Sum of diagonals: "+sum);

        //More efficient linear time complexity approach
        for(int i=0;i<matrix.length;i++){
            //primary diagonal
            sum=sum+matrix[i][i];

            //secondary diagonal 
            if(i!=matrix.length-1-i){
                sum=sum+matrix[i][matrix.length-1-i];
            }
            
        }
        System.out.println("SUm of the diagonal elements: "+sum);
    }
    public static void main(String args[]){

        int matrix[][]={
                            {1,2,3,4},
                            {5,6,7,8},
                            {9,10,11,12},
                            {13,14,15,16}
        };
        diagonalSum(matrix);




    }
    
}
