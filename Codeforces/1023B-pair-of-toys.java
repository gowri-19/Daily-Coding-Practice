import java.util.*;
public class cf1023B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long k=sc.nextLong();
        long min=Math.max(1,k-n);
        long max=(k-1)/2;
        System.out.print(Math.max(0,max-min+1));
    }
}