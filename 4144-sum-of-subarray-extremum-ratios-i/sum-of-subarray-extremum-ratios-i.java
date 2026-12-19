class Solution {
    public double extremumRatioSum(int[] nums) {
        double totalSum = 0.0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int maxVal = nums[i];
            int minVal = nums[i];
            for (int j = i; j < n; j++) {
                maxVal = Math.max(maxVal, nums[j]);
                minVal = Math.min(minVal, nums[j]);
                totalSum += (double) maxVal / minVal;
            }
        }
        return totalSum;
    }
}
