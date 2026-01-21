import java.util.*;

public class Array2D{

    public static boolean search(int matrix[][],int key){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(matrix[i][j]==key){
                    System.out.println("Key found in the matrix at cell: ("+i+","+j+")");
                    return true;
                };
            }

        }
        return false;
        
    }
    public static void main(String args[]){
        int matrix[][]=new int[3][3];

        int row=matrix.length, col=matrix[0].length;
        int key=0;

        Scanner sc=new Scanner(System.in);

        //Take input from user
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=sc.nextInt();
            }

        }

        search(matrix,key);
        if(search(matrix,key)==false){
            System.out.println("Key not found."); 
        }

//print the matrix elelments
        // for(int i=0;i<row;i++){
        //     for(int j=0;j<col;j++){
        //        System.out.print(matrix[i][j]+" ");
        //     }
        //     System.out.println();
        // }

    }
}