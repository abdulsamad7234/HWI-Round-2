class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int left = 0;
        int right = n - 1;
        int ptr = n - 1;

        while(left <= right){
            int first = nums[left] * nums[left];
            int second = nums[right] * nums[right];
            if(first >= second){
                ans[ptr--] = first;
                left++;
            }else{
                ans[ptr--] = second;
                right--;
            }
        }

        return ans;
    }
}