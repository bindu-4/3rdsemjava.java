//wap to store salary of 10 employee then display salary between 10000-30000

import java.util.Scanner;

public class array3 {
    public static void main(String args[]) {
        float[] salary = new float[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a salary of 10 employee");
        for (int i = 0; i < 10; i++) {
            salary[i] = sc.nextFloat();
        }
        System.out.println("display elements of an array");
        for (int i = 0; i < 10; i++) {
            if (salary[i] >= 10000 && salary[i] <= 30000) {
                System.out.println(salary[i]);
            }
        }
    }
}
