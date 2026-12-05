class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int children = numChildren + 1;
        int time = 0;
        while (true) {
            int childCandies = 8 + Math.max(0, 4 - numAdults);
            if (children <= childCandies) {
                return time;
            }
            children -= childCandies;
            numAdults = Math.max(0, numAdults - 4);
            time += 5;
        }
    }
}
