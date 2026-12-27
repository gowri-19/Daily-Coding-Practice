class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int min=0;
        while(x<100){
            if(x<70){
                min=fastRate;
            }
            else{
                min=slowRate;
            }
            if(min>t){
                break;
            }
            t-=min;
            x++;
        }
        return x;
    }
}