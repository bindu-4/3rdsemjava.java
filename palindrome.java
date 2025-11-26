import java.util.Scanner;

public class palindrome {
    public static void main(String args[])
    {
       int  s=0;
        Scanner sc=new Scanner(System.in);
      System.out.println("enter a number");
      int n=sc.nextInt();
      int temp=n;
      while(n>0){
         int r=n%10;
        s=s*10+r;
        n=n/10;
      }
      if(s==temp){
            System.out.println("number is plaindrome");
      }
       else{
        System.out.println("numbeer is not plaindrome");
      }
     
     
    }
        
    
    
}
