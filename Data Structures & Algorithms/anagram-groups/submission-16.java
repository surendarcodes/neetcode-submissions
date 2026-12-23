class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String word: strs) {
            char[] dict = new char[26];
            for(char c: word.toCharArray()) 
                dict[c - 'a']++;
            
            String key = String.valueOf(dict);
            if (!map.containsKey(key)) 
                map.put(key, new ArrayList<>());
            
            map.get(key).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
