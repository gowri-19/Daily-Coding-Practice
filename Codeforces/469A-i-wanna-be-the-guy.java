import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        Set<Integer>s=new TreeSet<>();
        int p=scan.nextInt();
        for(int i=0;i<p;i++){
            s.add(scan.nextInt());
        }
        int q=scan.nextInt();
        for(int i=0;i<q;i++){
            s.add(scan.nextInt());
        }
        List<Integer>l=new ArrayList<>(s);
        if(s.size()==n){
            System.out.print("I become the guy.");
        }
        else{
            System.out.print("Oh, my keyboard!");
        }
    }
}