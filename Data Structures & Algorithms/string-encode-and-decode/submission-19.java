class Solution {

    private static final String HASH = "#";
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str: strs) 
            sb.append(str.length()).append(HASH).append(str);
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i=0;
        while(i < str.length()) {
            int hashIndex = str.indexOf(HASH, i);
            int length = Integer.valueOf(str.substring(i, hashIndex));
            result.add(str.substring(hashIndex + 1, hashIndex + 1 + length));
            i = hashIndex + 1 + length;
        }
        return result;
    }
}
