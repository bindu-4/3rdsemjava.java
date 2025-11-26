import java.util.Scanner;

public class simpleinterest {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a principle");
        float p = sc.nextFloat();
        System.out.println("enter a time");
        float t = sc.nextFloat();
        System.out.println("enter a rate");
        float r = sc.nextFloat();
        float i = p * t * r / 100;
        System.out.println("simple interest is" + i);
    }
}
