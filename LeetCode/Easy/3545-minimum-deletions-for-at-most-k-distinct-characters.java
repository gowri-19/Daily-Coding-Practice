class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>m=new HashMap<>();
        for(char c:s.toCharArray()){
            m.put(c,m.getOrDefault(c,0)+1);
        }
        if(m.size()<=k){
            return 0;
        }
        List<Integer>l=new ArrayList<>(m.values());
        Collections.sort(l);
        int ans=0;
        while(l.size()>k){
            ans+=l.get(0);
            l.remove(0);
        }
        return ans;
    }
}