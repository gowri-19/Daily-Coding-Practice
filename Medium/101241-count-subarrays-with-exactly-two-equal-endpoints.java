class Solution {
    public int countSubarrays(int[] nums) {
        int c=0;
        int[] dupli=nums;
        Set<Integer>s=new HashSet<>();
        for(int x:dupli){
            if(s.contains(x)){
                c++;
            }
            else{
                s.add(x);
            }
        }
        return c;
    }
}