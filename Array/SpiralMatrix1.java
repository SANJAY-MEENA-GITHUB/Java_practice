public class SpiralMatrix1 {

    public static void printSpiral(int matrix[][]){
        int sr=0;
        int er=matrix.length-1;
        int sc=0;
        int ec=matrix[0].length-1;

        while(sr<=er && sc<=ec){
            //top
            for(int j=sc;j<=ec;j++){
                System.out.print(matrix[sr][j]+" ");
            }
            //Right
            for(int i=sr+1;i<=ec;i++){
               // System.out.println(ec+" "+i);
                System.out.print(matrix[i][ec]+" ");
            }

            //Bottom
            for(int j=ec-1;j>=sc;j--){
              //  System.out.println(er+" "+j);
                System.out.print(matrix[er][j]+" ");
            }

            //left
            for(int i=er-1;i>=sr+1;i--){
                System.out.print(matrix[i][sc]+" ");
            }

            sr++;
            er--;
            sc++;
            ec--;
        }

    }

    public static void main(String args[]){
        // int matrix[][]={
        //                 {1,2,3,4},
        //                 {5,6,7,8},
        //                 {9,10,11,12},
        //                 {13,14,15,16}
        // };

        int matrix1[][]={
            {1,2,3,4,5},
            {6,7,8,9,10},
            {11,12,13,14,15},
            {16,17,18,19,20},
            {21,22,23,24,25}
                               };

        // printSpiral(matrix);
        System.out.println();
        printSpiral(matrix1);
    }
    
}
