import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int t=scan.nextInt();
        while(t-->0){
            int a=scan.nextInt(),b=scan.nextInt(),c=scan.nextInt();
            if(a+b==c){
                System.out.print('+');
            }
            else{
                System.out.print('-');
            }
            System.out.println();
        }
    }
}