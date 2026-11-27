//Write a program to Find the greatest among two numbers. 
import java.util.*;
public class code1{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the first no.");
        int num1= sc.nextInt();
        System.out.println("Enter the second no.");
        int num2= sc.nextInt();
        if(num1>num2){
            System.out.println(" is greater then Num2");
        }else{
            System.out.println("Num2 is greater than Num1");
        }
    }
}