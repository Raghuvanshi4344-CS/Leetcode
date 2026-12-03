class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // 1. Calculate the sum of the first window of size k
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
        }
        
        int maxSum = currentSum;
        
        // 2. Slide the window from index k to the end of the array
        for (int r = k; r < nums.length; r++) {
            currentSum += nums[r] - nums[r - k]; // Add new right element, remove old left element
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return (double) maxSum / k;
    }
}
