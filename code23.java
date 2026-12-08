//Write a program to find the sum, Count & product of a given digit Example= 46425 
import java.util.*;
public class code23 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n= sc.nextInt();
        int sum=0;
        int p=1;
        int c=0;
       while(n>0){
        int last_no=n%10;
            sum=sum+last_no;
            p=p*last_no;
            c=c+1;
            n=n/10;
        }
        System.out.println("Sum of digits: "+sum);
        System.out.println("Product of digits: "+p);
        System.out.println("Count of digits: "+c);

    }
}
