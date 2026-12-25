class Solution {
    public int[] findDegrees(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[] ans=new int[m];
        for(int i=0;i<m;i++){
            int s=0;
            for(int j=0;j<n;j++){
                s+=matrix[i][j];
            }
            ans[i]=s;
        }
        return ans;
    }
}