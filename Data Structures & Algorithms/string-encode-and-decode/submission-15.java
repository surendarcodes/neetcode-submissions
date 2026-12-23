class Solution {

    private static String HASH = "#";
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s: strs) 
            sb.append(s.length()).append(HASH).append(s);
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i=0;
        while (i < str.length()) {
            int hashIndex = str.indexOf(HASH, i);
            int length = Integer.valueOf(str.substring(i, hashIndex));
            i = hashIndex + 1;
            String word = str.substring(i, length + i);
            result.add(word);
            i += length;
        }
        return result;
    }
}
