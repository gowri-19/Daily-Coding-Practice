import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        Set<Integer>s=new HashSet<>();
        List<Integer>l=new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            if(s.add(arr[i])){
                l.add(arr[i]);
            }
        }
        Collections.reverse(l);
        System.out.println(l.size());
        for(int x:l){
            System.out.print(x+" ");
        }
    }
}