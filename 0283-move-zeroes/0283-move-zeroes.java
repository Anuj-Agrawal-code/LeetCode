class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        
        int i = 0;
        int j = 0;
        while(i <= j && j < n)
        {
            if(nums[i] == 0)
            {
                if(nums[j] == 0)
                    j++;
                else
                {
                    int t = nums[i];
                    nums[i] = nums[j];
                    nums[j] = t;
                }
            }
            else
            {
                i++;
                if(nums[j] != 0)
                    j++;
            }
        }
    }
}