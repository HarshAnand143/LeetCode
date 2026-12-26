class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] cnt = new int[101];
        for (int i = 0; i < bulbs.size(); i++) {
            cnt[bulbs.get(i)]++;
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if ((cnt[i] & 1) == 1) {
                ans.add(i);
            }
        }
        return ans;
    }
}
