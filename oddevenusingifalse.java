//wap to check if the number is odd or even

import java.util.Scanner;

public class oddevenusingifalse{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        if(n%2==0)
        {
            System.out.println(n+"is a even number");
        }
        else
        {
            System.out.println(n+"is odd number");
        }
    }
}
