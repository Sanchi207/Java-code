//Write a program to Check the given digit is present in given number or not n=125464. 
import java.util.*;
public class code7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num=125464;
        System.out.println("Enter a no.:");
        int n=sc.nextInt();
        while(num>0){
            int rem=num%10;
            if(rem==n){
                System.out.println("It is present");
                return;
            }
            num=num/10;
        }
        System.out.println("It is not present");
    }
}