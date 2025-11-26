//wap to display series 1,1,2,3,5,8..........................upto 10th term 
public class fibonacci {
    public static void main(String args[]) {
        int a = 1, b = 1;
        for (int i = 1; i <= 10; i++) {
            int c = a + b;// 2 3 5
            System.out.println(a + " ");// 1 1 2
            a = b;// 1 2 3
            b = c;// 2 3 5
        }

    }
}
