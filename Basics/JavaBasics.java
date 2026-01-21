// Boilerplate java code 
import java.util.*;
public class JavaBasics{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        // System.out.print("Enter the value of a: ");
        // int a=sc.nextInt();
        // System.out.print("Enter the value of b: ");
        // int b=sc.nextInt();
        // // int sum=a+b;
        // // System.out.println("Sum of a&b is:"+sum);
        // System.out.println("Sum of a&b is:"+(a+b));
        // System.out.println("Product of a&b is:"+(a*b));

        // System.out.print("Enter the Radius of Circle: ");
        // float r=sc.nextFloat();
        // System.out.println("Area of Circle: "+ (3.14*r*r));

        // String name=sc.nextLine();
        // System.out.println("Name is: "+name);
        // int a=sc.nextInt();
        // System.out.println(a);
        // char ch=sc.nextChar(); // Error because nextChar() method does not exist.
        // float f=sc.nextFloat();
        // System.out.println(f);

        // System.out.println("Hello India");
        // System.out.println("Hello\tIndia\nSanjay\nMeena");
        // System.out.println("****\n***\n**\n*");

        // int a=10,b=50;
        // int c;
        // c=a;
        // String name="Tony Stark";
        // System.out.println(a);
        // System.out.println(c);
        // System.out.println(a+b);
        // System.out.println(name);
        // a=55;
        // System.out.println(a);
        // System.out.println(c);

// largest number in two number
        // int x=67;
        // int y=90;
        // if(x>y){
        //     System.out.println("X is greater than y");
        // }
        // else{
        //     System.out.println("X is less than y");
        // }


// //Even or odd
    // System.out.print("Enter a number: ");
    // int x=sc.nextInt();
    // if(x%2==0){
    //     System.out.println(x+ " is Even");
    // }
    // else{
    //     System.out.println("Nmber is ODD");
    // }

// // INCome Tax Calculator
    //     System.out.print("Enter your income: ");
    //        int income=sc.nextInt();
    //     if(income<500000){
    //         System.out.println("0% TAX.");
    //         }
    //     else if(income>500000 && income<1000000){
    //         System.out.println("20% TAX.");
    //         }
    //     else{
    //         System.out.println("30% TAx.");
    //         }

// // Largest among 3 numbers
    //     System.out.print("Enter the first number: ");
    //     int x=sc.nextInt();
    //     System.out.print("Enter the second number: ");
    //     int y=sc.nextInt();
    //     System.out.print("Enter the third number: ");
    //     int z=sc.nextInt();
    //     if(x>y && x>z){
    //         System.out.println("X is greatest.");
    //     }
    //     else if(y>z){
    //         System.out.println("Y is greatest.");
    //     }
    //     else{
    //         System.out.println("Z is greatest number.");
    //     }


// // Ternary Operator
    //     System.out.print("Enter the number: ");
    //     int num = sc.nextInt();
    //     String type=(num%2)==0?"Even":"ODD";
        //     System.out.println(type);


// While loop
    // while(true){
    //     System.out.println("Hii");
    // }
    
    // int i=0;
    // while(i<=10){
    //     System.out.println(i);
    //     i++;
    // }

    // Print first n natural number
    // System.out.print("Enter the value of n: ");
    // int n=sc.nextInt();
    // int i=1;
    // while(i<=n){
    //     System.out.println(i);
    //     i++;
    // }


    // Sum of first n natural numbers
    // System.out.print("Enter the value of n: ");
    // int n=sc.nextInt();
    // int sum=0;
    // int i=1;
    // while(i<=n){
    //     sum=sum+i;
    //     i++;
    // }
    // System.out.println(sum);

// For Loop
    // // Square Pattern
    // for(int i=0;i<4;i++){
    //     for(int j=0;j<4;j++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    // }


    // Reverse a number
    // int num=10899;
    // int sum=0,rem;
    // for(int i=0;i<5;i++){
    //     rem=num%10;
    //     sum=sum*10+rem;
    //     num=num/10;
    // }
    // System.out.println(sum);


// break statement
    // while(true){
    //     System.out.print("ENter the number: ");
    //     int num=sc.nextInt();
    //     if(num%10==0){
    //         break;
    //     }
    // }

    // Prime number or not
    System.out.print("Enter a number: ");
    int num=sc.nextInt();
    boolean isPrime=true;
    if(num==2){
        System.out.print("It is a prime number.");
    }else{
        for(int i=2;i<num;i++){
            if(num%i==0){
                System.out.print("It is not a prime number.");
                isPrime=false;
                break;
            }

        }
        if(isPrime==true){
         System.out.print("It is a prime number."); 
        }
    }


    }
}