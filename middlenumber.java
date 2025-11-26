//wap to display middle number amoing 3 number

import java.util.Scanner;

import java.util.Scanner;

public class middlenumber {
    
     public static void main(String args[]) {
         Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number");
        int a = sc.nextInt();
        System.out.println("enter a second number");
        int b = sc.nextInt();
        System.out.println("enter a third number");
        int c = sc.nextInt();
        if((a>b&&a<c)||(a>c&&a<b)){
            System.out.println("a is middle");
        }
        else if((b>a&&b<c)||(b<a&&b>c)){
            System.out.println("b is middle");
        }
        else{
            System.out.println("c is middle");
        }
    }
}