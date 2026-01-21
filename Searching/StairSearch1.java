public class StairSearch1 {
    public static boolean stairSearch(int matrix[][],int key){
//way-1
        // int row=0;
        // int col=matrix[0].length-1;
        // while(row<matrix.length && col>=0){
        //     if(matrix[row][col]==key){
        //         System.out.println("found index: ("+row+","+col+")");
        //         return true;
        //     }else if(matrix[row][col]>key){
        //         col--;
        //     }else{
        //         row++;
        //     }
        // }
        // System.out.println("Key not found.");
        // return false;

//Way-2
        int row=matrix.length-1;
        int col=0;

        while(row>=0 && col<matrix[0].length){
            if(matrix[row][col]==key){
                System.out.println("Keyy found at index: ("+row+","+col+")");
                return true;
            }else if(matrix[row][col]>key){
                row--;
            }else{
                col++;
            }
        }
        System.out.println("Key not found in the matrix.");
        return false;

    }
    public static void main(String args[]){
        int key=15;
        int matrix[][]={
                            {1,2,3,4},
                            {5,6,7,8},
                            {9,10,11,12},
                            {13,14,15,16} };

        stairSearch(matrix,key);

    }
    
}
