class Solution {
    public int[] getConcatenation(int[] A) {
        int n=A.length;
        int[] ans = new int[2*n];
        for(int i=0;i<n;i++){
            ans[i]=A[i];
            ans[i+n]=A[i];
        }
        return ans;
    }
}