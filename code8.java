//Write a program to Check whether a given character is lowercase, uppercase, digit, or other. 
import java.util.*;
public class code8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any thing");
        char ch=sc.next().charAt(0);
        if(ch>='A' && ch<='Z'){
            System.out.println("It is a uppercase");
        }
        else if(ch>='a'&& ch<='z'){
            System.out.println("It is a lowercase");
        }else if(ch>='0' && ch<='9'){
            System.out.println("it is a digit");
        }else{
            System.out.println("Special Symbol");
        }

    }
}
