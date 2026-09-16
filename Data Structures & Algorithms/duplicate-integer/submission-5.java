class Solution {
    public boolean hasDuplicate(int[] A) {
        int n = A.length;
        Set<Integer> seen = new HashSet<>();
        for(int num : A ){
            if(seen.contains(num)) return true;
            seen.add(num);
        }
        return false;
        
    }
}