//Write a program to Check whether a given number is positive or negative. 
import java.util.*;
public class code3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a no. ");
        int i= sc.nextInt();
        if(i<0){
            System.out.println("It is a Negative no.");
        }else{
            System.out.println("It is a Positive no.");
        }
    }
}
