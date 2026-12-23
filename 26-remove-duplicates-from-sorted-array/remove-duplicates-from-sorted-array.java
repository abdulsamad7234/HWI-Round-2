class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0;
        int count = 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] != nums[left]){
                nums[++left] = nums[i];
                count++;
            }
        }
        return count;
    }
}