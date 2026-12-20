class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] arr=nums;
        long t=0;
        int r=0;
        for(int i=0;i<arr.length;i++){
            if(i>0&&arr[i]==arr[i-1]){
                r++;
            }
            else{
                r=1;
            }
            t+=r;
        }
        return t;
    }
}