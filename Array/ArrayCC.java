import java.util.*;

public class ArrayCC{

    // public static int linearSearch(int arr[],int key){       //Linear Search for finding key element index    
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i]==key){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }

    // public static int largestElementLinearSearch(int arr[]){        //Linear Search for finding largest element from an array
    //     int x=Integer.MIN_VALUE;
    //     for(int i=0;i<arr.length;i++){
    //         if(x<arr[i]){
    //             x=arr[i];
    //         }
    //     }
    //     return x;
    // }
    // public static int smallestElementLinearSearch(int arr[]){        //Linear Search for finding Smallest element from an array
    //     int x=Integer.MAX_VALUE;
    //     for(int i=0;i<arr.length;i++){
    //         if(x>arr[i]){
    //             x=arr[i];
    //         }
    //     }
    //     return x;
    // }

    // public static int SearchElementBinarySearch(int arr[],int key){     //Binary Search to finding the index of an key element
    //     int start=0, end=arr.length-1;

    //     while(start<=end){
    //         int mid=(start+end)/2;
    //         if(arr[mid]==key){
    //             return mid;
    //         }
    //         if(arr[mid]>key){
    //             end=mid-1;
    //         }
    //         if(arr[mid]<key){
    //             start=mid+1;
    //         }
    //     }
    //     return -1;
    // }

// //Reverse an array
//     public static void reverseArray(int numbers[]){
//         int first=0,last=numbers.length-1;
//         while(first<last){
//                 int temp=numbers[first];
//                 numbers[first]=numbers[last];
//                 numbers[last]=temp;

//                 first++;
//                 last--;
//         }
//     }


// //Pairs in an Array
//      public static void pairsArray(int num[]){
//         for(int i=0;i<num.length;i++){
//                 for(int j=i+1;j<num.length;j++){
//                         System.out.print("("+num[i]+","+num[j]+")");
//                 }
//                 System.out.println();
//         }
// }


// Print Sub-Arrays of an Array
        // public static void printSubArray(int num[]){
        //         int count=0;
        //         for(int i=0;i<num.length;i++){
        //                for(int j=i;j<num.length;j++){
        //                         int sum=0;
        //                         for(int k=i;k<=j;k++){
        //                                 sum=sum+num[k];
        //                                 System.out.print(num[k]+" ");
                                        
        //                         }
        //                         count++;
        //                         System.out.println();
        //                         System.out.println("Sum of sub array elements: "+sum);
        //                }
        //                System.out.println();
        //         }
        //         System.out.println("Total no. of Sub-Arrays: "+count);

        // }

// //Maximum of sub-array sum 
//         public static void maxSubArraySum(int num[]){
//                 int maxSum=Integer.MIN_VALUE;
//                 for(int i=0;i<num.length;i++){
//                         for(int j=i;j<num.length;j++){
//                                 int currSum=0;
//                                 for(int k=i;k<=j;k++){
//                                         currSum=currSum+num[k];

//                                 }
//                                 System.out.println("Current sum of each sub array: "+currSum);
//                                 if(currSum>maxSum){
//                                         maxSum=currSum;
//                                 }
//                         }
//                 }
//                 System.out.println("Maximum sum of the sub arrayy is: "+maxSum);
//         }



    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);

        //System.out.println("Sanjay");

        // int arr[]=new int[10];  //array creation
        // String arr1[]= new String[5];   //array creation
        // int arr2[]={1,2,3,4,5,6};   //array creation
        // arr[2]=5;   //array update
        
        // for(int i=0;i<arr.length;i++){
        //     System.out.println(arr[i]);
        //     System.out.println(arr1[i]);
        //     System.out.println(arr2[i]);
        // }


        // int arr3[]=new int[5];
        // System.out.print("Enter the array elements: ");
        // for(int i=0;i<arr3.length;i++){     //array Input from user
        //     arr3[i]=sc.nextInt();
        // }
        // System.out.print("Array elements: ");
        // for(int i=0;i<arr3.length;i++){     //Print array elements
        //     System.out.print(arr3[i]+"\t");
        // }

        
        
//Linear Serarch( find the key element index)
        // int arr[]={22,44,54,67,8,9,3,11,66,88,4};
        // int key= 66;
        // int index=linearSearch(arr,key);
        // System.out.println("Searched array indexed: "+index);

//Linear Serarch( find the largest & Smallest element)
        // int arr[]={22,44,54,67,8,9,11,66,88,4};
        // System.out.println("Largest element of the array is: "+largestElementLinearSearch(arr));
        // System.out.println("Smallest element of the array is: "+smallestElementLinearSearch(arr));

//Binary Search(Finding largest element from an Sorted array)
        // int arr[]={2,4,6,8,10,12};
        // int key=10;
        // System.out.println("Index of the finded key is: "+SearchElementBinarySearch(arr,key));

//Binary Search(Finding largest element from an UnSorted array)
        // int arr[]={22,44,54,67,8,9,11,66,88,4};
        // Arrays.sort(arr);
        // int key=11; 
        // if(SearchElementBinarySearch(arr,key)==-1){
        //     System.out.println("Element does not exist in the array.");
        // }else{
        // System.out.println("Index of the finded key is: "+SearchElementBinarySearch(arr,key));
        // }

//Reverse an array
        // int numbers[]={1,3,5,7,9};
        // reverseArray(numbers);

        // for(int i=0;i<numbers.length;i++){
        //         System.out.print(numbers[i]+" ");
        // }

//Pairs in an Array
        //int num[]={2,4,6,8,10};
        //pairsArray(num);

// Print Sub-Arrays of an Array & no. of sub-array & sum of each sub array
        // int num[]={2,4,6,8,10};
        // printSubArray(num);

//Maximum of sub-array sum
        // int num[]={2,4,6,8,10};
        // maxSubArraySum(num);




    }
}