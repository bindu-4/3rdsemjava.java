
//wap to check sum of individual digits of a number
import java.util.Scanner;

public class sumofindividual {
    public static void main(String args[]) {
        int s = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();

        while (n != 0) {
            int r = n % 10;
            s = s + r;
            n = n / 10;
        }
        System.out.println("sum of digitts is" + s);
    }
}
