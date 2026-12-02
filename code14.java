//Write a program to find the sum of all even number from the given number  
import java.util.*;
public class code14 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the no: ");
        int n=sc.nextInt();
        int sum=0;
        for(int i=0; i<=100;i++){
            if(i%2==0){
                //sum=sum+i;
                sum+=i;
            }
        }
        System.out.println("Sum of all even number: "+sum);

        }}