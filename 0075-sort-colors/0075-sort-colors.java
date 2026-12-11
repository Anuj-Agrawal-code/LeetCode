class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;

        int l = 0;
        int mid = 0;
        int r = n - 1;

        while(mid <= r)
        {
            if(nums[mid] == 1)
                mid++;
            else if(nums[mid] == 0)
            {
                int t = nums[l];
                nums[l] = nums[mid];
                nums[mid] = t;
                l++;
                mid++;
            }
            else
            {
                int t = nums[r];
                nums[r] = nums[mid];
                nums[mid] = t;
                r--;
            }
        }
    }
}