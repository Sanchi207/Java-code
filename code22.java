//Write a program to find the smallest and greatest digit from a given number. 
import java.util.*;
public class code22 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number:");
        int n= sc.nextInt();
        int max=0;
        int min=9;
        while(n>0){
            int last_no=n%10;
            if(last_no>max){
                max=last_no;
            }
            if(last_no<min){
                min=last_no;
            }
            n=n/10;
        }
        System.out.println("Maximum digit= "+max);
        System.out.println("Minimum digit= "+min);

    }}
