class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq=new int[26];
        int s=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            int index=chars.indexOf(ch);
            if(index!=-1&&freq[ch-'a']<limits[index]){
                s++;
            }
            freq[ch-'a']++;
        }
        return s;
    }
}