class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (String str: strs) {
            int count = 0;
            while (count < Math.min(prefix.length(), str.length())) {
                if (prefix.charAt(count) != str.charAt(count))
                    break;
                count++;
            }
            prefix = prefix.substring(0, count);
        }
        return prefix;
    }
}