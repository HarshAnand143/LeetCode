class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 100) {
            int cost = slowRate;
            if (x < 70) {
                cost = fastRate;
            }
            if (t < cost) {
                break;
            }
            t -= cost;
            x++;
        }
        return x;
    }
}
