import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        int l=0,u=0;
        for(int i=0;i<s.length();i++){
            if(Character.isUpperCase(s.charAt(i))){
                u++;
            }
            else{
                l++;
            }
        }
        if(u<l){
            System.out.print(s.toLowerCase());
        }
        else if(u>l){
            System.out.print(s.toUpperCase());
        }
        else{
            System.out.print(s.toLowerCase());
        }
    }
}