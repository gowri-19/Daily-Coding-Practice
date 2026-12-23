class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        int[] arr=new int[n];
        int k=0;
        Set<Integer>s=new HashSet<>();
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<=i;j++){
                s.add(A[j]);
            }
            for(int j=0;j<=i;j++){
                if(s.contains(B[j])){
                    c++;
                }
            }
            arr[k++]=c;
        }
        return arr;
    }
}