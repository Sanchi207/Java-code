//Write a program to check the last digit is even or odd Example=545785 
import java.util.*;
public class code21 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a no.: ");
    int n=sc.nextInt();
    int last_no=n%10;
    System.out.println("Last no. is: "+last_no);
    if(last_no%2==0){
        System.out.println("Last digit is Even");
    }else{
        System.out.println("Last digit is Odd");
    }
    }}