class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double maxAvg = Integer.MIN_VALUE;
        
        double sum = 0;
        for(int i = 0; i < k; i++){
            sum += nums[i];
        }

        maxAvg = Math.max(maxAvg, sum / k);

        int left = 0;
        for(int i = k; i < n; i++){
            sum -= nums[left++];
            sum += nums[i];
            
            maxAvg = Math.max(maxAvg, sum / k);
        }

        return maxAvg;
    }
}