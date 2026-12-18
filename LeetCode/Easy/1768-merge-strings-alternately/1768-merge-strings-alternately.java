class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();
        int n = word1.length();
        int m = word2.length();
        int maxLen = Math.max(n, m);

        for (int i = 0; i < maxLen; i++) {
            if (i < n) {
                result.append(word1.charAt(i));
            }
            if (i < m) {
                result.append(word2.charAt(i));
            }
        }

        return result.toString();
    }
}
