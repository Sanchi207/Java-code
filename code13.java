//Write a program to find the sum of natural number 
import java.util.*;
public class code13 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
           System.out.println("Enter the number: ");
           int n=sc.nextInt();
           int s=0;
           for(int i=1;i<=n; i++){
            s=s+i;
           }
           System.out.println("Sum of natural number: "+s);

        }

        }