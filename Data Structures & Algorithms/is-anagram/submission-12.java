class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.equals(t))
            return true;
        int[] dict = new int[26];
        for(char c: s.toCharArray()) 
            dict[c - 'a']++;
        
        for(char c: t.toCharArray())
            dict[c - 'a']--;
        
        for (int count: dict) {
            if (count != 0)
                return false;
        }

        return true;
    }
}
