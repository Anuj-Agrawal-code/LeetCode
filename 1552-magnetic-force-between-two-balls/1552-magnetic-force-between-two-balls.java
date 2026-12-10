class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);

        int n = position.length;
        
        int mini = Integer.MAX_VALUE;
        int maxi = 0;
        for(int i = 0; i < n; i++)
        {
            mini = Math.min(mini, position[i]);
            maxi = Math.max(maxi, position[i]);
        }

        int l = 1;
        int r = maxi - mini;

        int ans = -1;
        while(l <= r)
        {
            int mid = l + (r - l)/2;

            if(check(position, mid, m))
            {
                ans = mid;
                l = mid + 1;
            }
            else
                r = mid - 1;
        }
        return ans;
    }
    

    public static boolean check(int[] arr,int mid, int m)
    {
        

        int balls = m;
        balls--;        //first index mai place kardo ball ko 

        int prevBall = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] - prevBall >= mid)
            {
                balls--;
                prevBall = arr[i];
            }

            if(balls == 0)
                break;
        }
        return balls <= 0;
    }
}