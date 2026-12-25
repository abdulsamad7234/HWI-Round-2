class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int pos = 0;
        int neg = 0;

        int[] ans = new int[n];
        int ptr1 = 0;
        int ptr2 = n / 2;
        for(int i = 0; i < n; i++){
            if(nums[i] > 0){
                ans[ptr1++] = nums[i];
            }else{
                ans[ptr2++] = nums[i];
            }
        }

        ptr1 = 0;
        ptr2 = n / 2;
        int ptr3 = 0;
        while(ptr2 < n){
            nums[ptr3++] = ans[ptr1++];
            nums[ptr3++] = ans[ptr2++];
        }

        return nums;
    }
}