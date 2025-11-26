import java.util.Scanner;

public class smallest {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a first number");
        int a = sc.nextInt();
        System.out.println("enter a second number");
        int b = sc.nextInt();
        System.out.println("enter a third numbber");
        int c = sc.nextInt();
        int s = (a < b) ? a : b;
        int small = (s < c) ? s : c;
        System.out.println("smallest number is" + small);
    }

}
