// Write a program to print the multiplication table of a given number 
import java.util.*;
public class code17 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a No.: ");
    int n = sc.nextInt();
    for(int i=1; i<=10;i++){
        int a=n*i;
        System.out.println(n+" * "+i+" = "+a);

    }
}
}