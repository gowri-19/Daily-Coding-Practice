class Solution {
    public int countDistinctIntegers(int[] nums) {
        int n=nums.length;
        int k=0;
        int[] arr=new int[2*n];
        for(int i=0;i<arr.length;i++){
            if(i>=n){
                arr[i]=r(nums[k]);
                k++;
            }
            else{
                arr[i]=nums[i];
            }
        }
        Set<Integer>s=new HashSet<>();
        for(int x:arr){
            s.add(x);
        }
        return s.size();
    }
    public int r(int n){
        int rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return rev;
    }
}