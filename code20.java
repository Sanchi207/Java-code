//Write a program to find sum, product and count of factor of a given number
import java.util.*;
public class code20 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a no.: ");
    int n=sc.nextInt();
    int c=0;
    int p=1;
    int sum=0;
    for(int i=1;i<=n;i++){
      if(n%i==0){
        System.out.println(i);
      p=p*i;
      c=c+1;
      sum=sum+i;
      }
    }
    System.out.println("Sum: "+sum);
    System.out.println("Product: "+p);
    System.out.println("Count: "+c);

}
}