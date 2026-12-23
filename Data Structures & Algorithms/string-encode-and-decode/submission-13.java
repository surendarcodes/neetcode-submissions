class Solution {

    private String HASH = "#";
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str: strs) {
            sb.append(str.length()).append(HASH).append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int hashIdx = str.indexOf(HASH, i);
            int length = Integer.valueOf(str.substring(i, hashIdx));
            i = hashIdx + 1;
            String word = str.substring(i, i + length);
            result.add(word);
            i += length;
        }
        return result;
    }
}
