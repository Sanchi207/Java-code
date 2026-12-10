// Write a program to check whether a number is a perfect square or not.
// import java.util.*;
// public class code24 {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter the number: ");
//         int n=sc.nextInt();
//         int i=1;
//         while(i*i<n){
//             i++;
//         }
//         if(i*i==n){
//             System.out.println(n+" is a perfect square");
//         }
//         else{
//             System.out.println("Not a perfect square");
//         }
//     }
    
// }
// Write a program to check whether a number is a perfect square or not.
import java.util.*;
public class code24 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
      for(int n=1; n<=1000; n++){
        int i=1;
        while(i*i<n){
            i++;
        }
        if(i*i==n){
            System.out.println(n);
        }
    }
      
    }
    
}

