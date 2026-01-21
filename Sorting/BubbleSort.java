public class BubbleSort {

    public static void sorting(int arr[]){
        for(int term=0;term<arr.length-2;term++){
            for(int j=0;j<arr.length-1-term;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

    }

    public static void printSortedArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]={5,3,4,2,6};
        sorting(arr);
        printSortedArray(arr);
    }
    
}
