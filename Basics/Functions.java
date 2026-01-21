import java.util.*;
public class Functions{

    // public static int HelloDuniya(){
    //     System.out.println("Hello Duniya...");
    //     System.out.println("Hello Duniya...");
    //     System.out.println("Hello Duniya...");

    // return 0;
    // }

    // public static int sum(int a,int b){
    //     int res=a+b;

    //     return res;
    // }

    // public static int mul(int a,int b){
    //     int res=a*b;

    //     return res;
    // }




    public static int factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    public static int binomialCofficient(int n,int r){
        int n_factorial=factorial(n);
        int r_factorial=factorial(r);
        int p=n-r;
        int n_r_factorial=factorial(p);

        int result=n_factorial/(r_factorial*n_r_factorial);

        return result;

    }



    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        // HelloDuniya();
        // System.out.print("Enter the first number: ");
        // int x=sc.nextInt();
        // System.out.print("Enter the second number: ");
        // int y=sc.nextInt();

        // int result=sum(x,y);
        // System.out.println("Sum is :"+result);

        // int res=mul(x,y);
        // System.out.println("Sum is :"+res);


// Factorial
        // System.out.print("Enter the value for factorial: ");
        // int n=sc.nextInt();
        // System.out.println(factorial(n));

        // Binomial COfficient calculate(nCr)
        System.out.print("Enter the value of n: ");
        int n=sc.nextInt();
        System.out.print("Enter the value of r: ");
        int r=sc.nextInt();
        System.out.println("Binomial Cofficient of"+n+"C"+r+"is :" + binomialCofficient(n,r));





    }
}