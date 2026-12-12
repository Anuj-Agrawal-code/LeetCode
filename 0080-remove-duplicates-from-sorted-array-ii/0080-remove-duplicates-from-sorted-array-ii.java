class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        
        int k = 0;
        int u = 0;
        for(int i = 0; i < n; i++)
        {
            int key = nums[i];
            int count = 0;
            while(i < n && key == nums[i])
            {
                if(count < 2)
                    count++;
                i++;
            }
            k += count;
            i--;
            
            while(u < k)
                nums[u++] = key;
        }
        return k;
    }
}