
class Solution {
    public int majorityElement(int[] nums) {
        int ele = -1;
        int cnt = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (cnt == 0) {
                cnt++;
                ele = nums[i];
            } else {
                if (ele == nums[i]) {
                    cnt++;
                } else {
                    cnt--;
                }
            }
        }

        int c = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == ele) {
                c++;
            }
        }

        if (c > n / 2) {
            return ele;
        }

        return -1;
    }
}
