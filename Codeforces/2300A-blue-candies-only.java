import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int t=scan.nextInt();
        while(t-->0){
            int n=scan.nextInt();
            String s=scan.next();
            int ans=0,run=0;
            for(int i=0;i<n;i++){
                if(s.charAt(i)=='R'){
                    run++;
                }
                else
                {
                    ans+=run/2+1;
                    run=0;
                }
                
            }
            ans+=run/2;
            System.out.println(ans);
        }
        scan.close();
    }
}