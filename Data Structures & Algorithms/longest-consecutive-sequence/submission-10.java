class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> dict = new HashSet<>();
        for (int num: nums)
            dict.add(num);
        
        int result = 0;
        for (int num: nums) {
            if (!dict.contains(num - 1)) {
                int length = 0;
                while (dict.contains(num + length))
                    length++;                
                result = Math.max(length, result);
            }
        }
        return result;
    }
}
