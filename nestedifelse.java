import java.util.Scanner;

public class nestedifelse {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a first number");
        int a = sc.nextInt();
        System.out.println("enter a second number");
        int b = sc.nextInt();
        System.out.println("enter a third number");
        int c = sc.nextInt();
        if (a > b) {
            if (a > c) {
                System.out.println("greatesr number is" + a);

            } else {
                System.out.println("greatest number is" + c);
            }
        } else {
            if (b > c) {
                System.out.println("greatest number is" + b);
            } else {
                System.out.println("greatesr number is" + c);
            }

        }
    }

}
