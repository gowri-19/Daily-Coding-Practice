class Solution {
    public int findMin(int[] nums) {
        Set<Integer>s=new HashSet<>();
        for(int x:nums){
            s.add(x);
        }
        int min=Integer.MAX_VALUE;
        for(int x:nums){
            if(x<min){
                min=x;
            }
        }
        return min;
    }
}