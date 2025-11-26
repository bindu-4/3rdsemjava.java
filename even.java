import java.util.Scanner;

public class even {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any numer");
        int n = sc.nextInt();
        String s = (n % 2 == 0) ? "even" : "odd";
        System.out.println("number is" + s);

    }
}
