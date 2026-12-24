class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n=nums.length,flip=0,ans=0;
        for(int i=0;i<n;i++){
            if(i>=k && nums[i-k]>1){
                flip=1-flip;
            }
            if(nums[i]==flip){
                if(i+k>n){
                    return -1;
                }
                nums[i]+=2;
                flip=1-flip;
                ans++;
            }
        }
        return ans;
    }
}