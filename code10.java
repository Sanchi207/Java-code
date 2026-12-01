// Write a program to Check the given character are present in string or not. 
import java.util.*;
public class code10 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter value jan pran name= ");
        String name= sc.nextLine();
        System.out.println("Enter any character from your nice name: ");
        char ch=sc.next().charAt(0);
        boolean found=false;
        for(int i=0; i<name.length(); i++){
            if(name.charAt(i)==ch){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Character matched");
        }else{
            System.out.println("Character not found");
        }

    
    }
    }