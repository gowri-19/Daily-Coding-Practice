import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int t=scan.nextInt();
        while(t-->0){
            char ch=scan.next().charAt(0);
            if("codeforces".indexOf(ch)!=-1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
