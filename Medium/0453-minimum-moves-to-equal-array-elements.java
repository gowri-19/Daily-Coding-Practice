class Solution {
    public int minMoves(int[] nums) {
        int min=Integer.MAX_VALUE;
        int m=0;
        for(int x:nums){
            if(x<min){
                min=x;
            }
        }
        for(int x:nums){
            m+=x-min;
        }
        return m;
    }
}