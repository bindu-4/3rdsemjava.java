import java.util.Scanner;

public class area {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a length");
        int l = sc.nextInt();
        System.out.println("enter a breadth");
        int b = sc.nextInt();
        int a = l * b;
        System.out.println("area of rectangle is" + a);
    }

}
