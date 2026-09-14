public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> M = new HashMap<>();  
        for (int i = 0; i < nums.length; i++) {
            M.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (M.containsKey(diff) && M.get(diff) != i) {
                return new int[]{i, M.get(diff)};
            }
        }
        return new int[0];
    }
}
