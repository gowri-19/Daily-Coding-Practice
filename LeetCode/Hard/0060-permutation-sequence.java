class Solution {
    public String getPermutation(int n, int k) {
        int fact=1;
        for(int i=1;i<n;i++){
            fact*=i;
        }
        List<Integer>l=new ArrayList<>();
        for(int i=1;i<=n;i++){
            l.add(i);
        }
        k--;
        StringBuilder ans=new StringBuilder();
        while(true){
            int index=k/fact;
            ans.append(l.get(index));
            l.remove(index);
            if(l.size()==0){
                break;
            }
            k%=fact;
            fact/=l.size();
        }
        return ans.toString();
    }
}