class Solution {
    public long findPermutationDifference(String s, String t) {
        int[] from=new int[26];
        long sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int j=t.indexOf(ch,from[ch-'a']);
            sum+=Math.abs(i-j);
            from[ch-'a']=j+1;
        }
        return sum;
    }
}