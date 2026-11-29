class Solution {
    public int findMirrorException(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++)
            set.add(nums[i]);
        
        for(int i = 0; i < nums.length; i++)
        {
            int n = nums[i];
            int digit = 0;
            int new_int = 0;
            while(n > 0)
            {
                digit = n % 10;
                n /= 10;
                new_int = new_int * 10 + digit;
            }
            if(!set.contains(new_int))
                return nums[i];
        }
        return -1;
    }
}