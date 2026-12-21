class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] limitMap = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            limitMap[chars.charAt(i) - 'a'] =limits[i];
        }
        int score = 0;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (limitMap[idx] > 0) {
                score++;
                limitMap[idx]--;
            }
        }
        return score;
    }
}
