//wap to check sum pf individual digit is reverse

import java.util.Scanner;

public class reverse {
  public static void main(String args[]) {
    int s = 0;
    Scanner sc = new Scanner(System.in);
    System.out.println("enter a number");
    int n = sc.nextInt();

    while (n != 0) {
      int r = n % 10;
      s = s * 10 + r;
      n = n / 10;
    }
    System.out.println("sum of digitts is" + s);
  }
}
