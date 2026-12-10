class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if(n < (long)m*k)
            return -1;
        
        int l = Integer.MAX_VALUE;
        int r = 0;
        for(int i = 0; i < n; i++)
        {
            l = Math.min(l, bloomDay[i]);
            r = Math.max(r, bloomDay[i]);
        }
        int ans = -1;
        while(l <= r)
        {
            int mid = l + (r - l)/2;

            if(check(bloomDay, mid, m, k))
            {
                ans = mid;
                r = mid - 1;
            }
            else
                l = mid + 1;
        }
        return ans;
    }

    public static boolean check(int [] arr,int x, int m, int k)
    {
        int count = 0;
        long flo = 0;
        int bouquets = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] <= x)
                flo++;
            else
            {
                bouquets += flo/k;
                flo = 0;
            }
        }
        bouquets += flo/k;       //if flo remains and is not checked bcz arr ends loop ends

        return m <= bouquets;
    }
    
}