class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int r=minutesToTest/minutesToDie;
        int s=r+1;
        int p=0;
        int t=1;
        while(t<buckets){
            t*=s;
            p++;
        }
        return p;
    }
}