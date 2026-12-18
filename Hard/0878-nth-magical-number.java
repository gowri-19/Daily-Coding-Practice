class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long mod=1000000007;
        long lcm=(long) a*b/gcd(a,b);
        long low=1;
        long high=(long) n*Math.min(a,b);
        while(low<high){
            long mid=low+(high-low)/2;
            long c=mid/a+mid/b-mid/lcm;
            if(c<n){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return (int) (low%mod);
    }
    public int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
}