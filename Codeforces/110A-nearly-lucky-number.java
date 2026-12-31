import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String s=scan.next();
        int c=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='4'||s.charAt(i)=='7'){
                c++;
            }
        }
        if(c==4||c==7){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }
    }
}