import java.util.Scanner;
//wap to find greatest number using array
public class array {
    public static void main(String args[]){
        int[]num=new int[10];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a 10 number");
        for(int i=0;i<10;i++){
            num[i]=sc.nextInt();
           }
           int large=num[0];
           for(int i=0;i<10;i++){
            if(num[i]>large){
                large=num[i];
            }
           }
           System.out.println("largest number is"+large);
    }
    
}
