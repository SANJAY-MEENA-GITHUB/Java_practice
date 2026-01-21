// public class Recursion {
//     //decreasing values print
//     public static void  printDec(int n){
//         if(n<1){
//             return;
//         }
//         System.out.print(n+" ");
//         printDec(n-1);
//     }
//     public static void main(String[] args) {
//         int n=10;
//         printDec(n);
//     }    
// }


//Calculate the factorial
// public class Recursion{
//     public static int factorial(int n){
//         if(n==0){
//             return 1;
//         }
//         int fn1=factorial(n-1);
//         int fact=n*factorial(n-1);
//         return fact; 
//     }
//     public static void main(String[] args) {
//         System.out.println(factorial(5));        
//     }
// }


//Sum of n natural numbers
// public class Recursion{
//     public static int sum(int n){
//         if(n==1){
//             return 1;
//         }
//         int Snm1=sum(n-1);
//         int Sn=n+Snm1;
//         return Sn;
// }
//     public static void main(String[] args) {
//         System.out.println(sum(10));   
//     }
// }


// // nth number of fibbonachi  series
// public class Recursion{

//     public static int fib(int n){
//         if( n==0 || n==1){
//             return n; 
//         }

//         int fnm1=fib(n-1);
//         int fnm2=fib(n-2);
//         int fn=fnm1+fnm2;
//         return fn;
//     }

//     public static void main(String[] args) {
        
//     }
// }





//Recursion function to print numbers in increasing order
// public class Recursion{

//     public static void printInc(int n){
//         if(n<1){
//             return;
//         }
//         printInc(n-1);
//         System.out.println(n);
//     }
//     public static void main(String[] args) {
//         printInc(5);
//     }
// }



// //calculate factorial of number
// public class Recursion{

//     public static int factorial(int n){
//         if(n==0){
//             return 1;
//         }

//         int f=n*factorial(n-1);

//         return f;
//     }
//     public static void main(String[] args) {
//         System.out.println(factorial(5));
//     }
// }


// // calculate sum of n numbers
// public class Recursion{

//     public static int sum(int n){
//         if(n==1){
//             return 1;
//         }

//         int f=n+sum(n-1);

//         return f;
//     }
//     public static void main(String[] args) {
//         System.out.println(sum(5));
//     }
// }


// //fibonacci series nth term
// public class Recursion{

//     public static int fib(int n){
//         if(n==0 || n==1){
//             return n;
//         }

//         // int fnm1=fib(n-1);
//         // int fnm2=fib(n-2);
//         // int fn=fnm1+fnm2;

//         int fn=fib(n-1)+fib(n  -2);

//         return fn;
        
//     }
//     public static void main(String[] args) {
//         System.out.println(fib(6));
//     }
// } 

//Check if a given array is sorted or not
public class Recursion{

    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }

        if(arr[i]>arr[i+1]){
            return false;
        }

        return isSorted(arr, i+1);
        
        
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println(isSorted(arr,0));
    }
} 