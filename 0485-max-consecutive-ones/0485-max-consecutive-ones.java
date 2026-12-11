class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i = 0;
        int j = 0;
        int n = nums.length;
        int max = 0;
        if(n == 1)
            return nums[0];

        while(i <= j && j < n)
        {
            if(nums[j] != 0)
                j++;
            else
            {
                max = Math.max(max, j - i);
                i = j;
                i++;
                j++;

            }
        }
        max = Math.max(max, j - i);

        return max;
    }
}