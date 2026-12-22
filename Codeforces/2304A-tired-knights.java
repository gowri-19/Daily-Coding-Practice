import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int t=scan.nextInt();
        while(t-->0){
            int n=scan.nextInt();
            int b=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                int num=scan.nextInt();
                int d=(i==0||i==n-1)?1:2;
                b=Math.max(b,num-d);
            }
            System.out.println(b);
        }
    }
}