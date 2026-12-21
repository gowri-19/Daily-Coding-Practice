import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        while(n-->0){
            int a=scan.nextInt();
            int sum=0;
            while(a>0){
                sum+=a%10;
                a/=10;
            }
            System.out.println(sum);
        }
    }
}