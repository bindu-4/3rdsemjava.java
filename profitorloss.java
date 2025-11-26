import java.util.Scanner;

public class profitorloss {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a selling price");
        float sp = sc.nextFloat();
        System.out.println("enter a cost price");
        float cp = sc.nextFloat();
        String s = (cp > sp) ? "loss" : "profit";
        System.out.println("the number is" + s);

    }

}
