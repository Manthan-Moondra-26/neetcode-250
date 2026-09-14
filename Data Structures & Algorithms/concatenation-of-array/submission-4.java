class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] A = new int[n*2];
        for(int i=0;i<n;i++){
            A[i]=A[i+n]=nums[i];
        }
        return A;
    }
}