class Solution {
    public int[] getConcatenation(int[] nums) {
        int size = nums.length;
        int newSize = size * 2;
        int[] result = new int[newSize];
        for (int i=0; i < size; i++) {
            result[i] = result[size + i] = nums[i];
        }
        return result;
    }
}