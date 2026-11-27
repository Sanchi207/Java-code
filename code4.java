//Write a program to Check whether a number is even or odd. 
import java.util.*;
public class code4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number to check whether it's even or odd.");
        int i= sc.nextInt();
        if(i%2==0){
            System.out.println("It is a Even no.");
        }else{
            System.out.println("It is a Odd no.");
        }
    }
}
