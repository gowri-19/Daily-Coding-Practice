import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int c=0;
        for(int i=0;i<n;i++){
            int p=scan.nextInt();
            int q=scan.nextInt();
            if(Math.abs(p-q)>=2){
                c++;
            }
        }
        System.out.print(c);
    }
}