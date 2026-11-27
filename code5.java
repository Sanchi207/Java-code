//Write a program to Check whether a person is eligible to vote or not.
import java.util.*;
public class code5 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your age to check your eligibilty to vote:");
    int age= sc.nextInt();
    if(age>=18){
        System.out.println("You are Eligible to vote");
    }else{
        System.out.println("you are not Eligible to vote");
    }
    }
}
