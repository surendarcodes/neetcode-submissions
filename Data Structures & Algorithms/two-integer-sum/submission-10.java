class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> dict = new HashMap<>();
        int[] arr = new int[2];
        for (int i=0; i<nums.length; i++) {
            int diff = target - nums[i];
            if (dict.containsKey(diff)) {
                return new int[] {dict.get(diff), i};
            }
            dict.put(nums[i], i);
        }
        return new int[] {-1, -1};
    }
}
