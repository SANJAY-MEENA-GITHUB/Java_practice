import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
public class string {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        // char arr[]={'a','b','c','d'};
        // String str="abcd";
        // String str2=new String("Hii Java");

        // System.out.println(str);
        // System.out.println(arr);
        // System.out.println(str2);

        // System.out.println(str.length());
        // System.out.println(arr.length);

//String Input from user
        // String name=sc.nextLine();
        // System.out.println(name);

//String length() method
        // String name="Tony Stark";
        // System.out.println(name.length());

//String Concatnation
        // String s1="Sanju";
        // String s2="Meena";
        // s1=s1+s2;
        // System.out.println(s1);
        // System.out.println(s1+s2);
        // String result=s1.concat(s2);
        // System.out.println(result);

//Character Extraction
        // String s="Toney Stark";
        // for(int i=0;i<s.length();i++){
        //     System.out.print(s.charAt(i)+ " ");
        // }

//Check String is palindrome or not
        // System.out.println("Enter the string: ");
        // String str=sc.nextLine();

        // boolean isPalindrome=true;

        // for(int i=0;i<str.length()/2;i++){
        //     if(str.charAt(i)!=str.charAt(str.length()-1-i)){
        //         System.out.print("String is not a palindrome.");
        //         isPalindrome=false;
        //         break;

        //     }
        // }
        // if(isPalindrome==true){
        //     System.out.println("String is palindrome");
        // }

//Sortest path to source to destinaltion 
        // String path="WNEENESENNN";
        // int x=0,y=0;

        // for(int i=0;i<path.length();i++){
        //     if(path.charAt(i)=='N'){
        //         y++;
        //     }else if(path.charAt(i)=='S'){
        //         y--;
        //     }else if(path.charAt(i)=='E'){
        //         x++;
        //     }else if(path.charAt(i)=='W'){
        //         x--;
        //     }
        // }
        // int x2=x*x;
        // int y2=y*y;
        // System.out.println("Distance: "+Math.sqrt(x2+y2));

//Substring extraction
        // String s = "Programming";
        // System.out.println(s.substring(1,3));
        // System.out.println(s.substring(3));

//String Comparison
        // String s1="Tony";
        // String s2="Tony";
        // String s3=new String("Tony");


        // //Compare at object level
        // if(s1==s2){
        //     System.out.println("Equals");
        // }else{
        //     System.out.println("Not equals");
        // }

        // if(s1==s3){
        //     System.out.println("Equals");
        // }else{
        //     System.out.println("Not equals");
        // }

        // //comparision on the basic on value
        // if(s1.equals(s3)){
        //     System.out.println("Equals");
        // }else{
        //     System.out.println("Not equals");
        // }
        

// //String Manipulation
//         String s = "Hello";
//         s=s.toUpperCase();
//         System.out.println(s); // Output: HELLO
//        // System.out.println(s.toLowerCase()); // Output: hello


//Check string is empty or not
        // String emptyStr = " ";
        // System.out.println(emptyStr.isEmpty()); // 
        // System.out.println("  ".isBlank()); //  (ignores spaces) 
        
//Trim Spaces
        // String s=" Hello  India";
        // System.out.println(s.length());
        // System.out.println(s.trim().length());

//Replacing string / character
        // String s="Python Programming is a simple coding language";
        // System.out.println(s.replace("Python","Java"));
        // System.out.println(s.replace("o","O"));

//Checking presence of a substring
        // String s="Hello India I am sanjay citizen of India";
        // System.out.println(s.contains("sanjay"));
        // System.out.println(s.contains("Meena"));





sc.close();

    }
    
}
