public class Practice {

    public static void selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int small=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[small]>arr[j]){
                    small=j;
                }
            }
            int temp=arr[small];
            arr[small]=arr[i];
            arr[i]=temp;
        }

    }
    public static void main(String args[]){
        // System.out.println("Sanjay Meena");
        // String fruits[]={"apple","mango","orangge"};
        // int numbers[]={1,2,3,4,5,6,7};
        // System.out.println(numbers);
        // System.out.println(fruits);

        int arr[]={4,3,6,7,1};
        selectionSort(arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }



    }
    
}

