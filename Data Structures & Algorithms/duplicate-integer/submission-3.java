class Solution {
    public boolean hasDuplicate(int[] A) {
        Arrays.sort(A);
        int n = A.length;
        for(int i=0;i<n-1;i++){
            if(A[i]==A[i+1]) return true;
        }
        return false;
    }
}