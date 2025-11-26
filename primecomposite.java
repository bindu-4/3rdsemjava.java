
import java.util.Scanner;
public class primecomposite {
    public static void main(String args[]) {
      int c=0;
        Scanner sc=new Scanner(System.in);
      System.out.println("enter a number");
      int n=sc.nextInt();
      for(int i=1;i<=n;i++){
        if(n%i==0)
        c=c+1;
      }
      if(c==2){
        System.out.println(n+"is prime number");
      }
      else{
        System.out.println(n+"is composite number");
      }
    }
}
