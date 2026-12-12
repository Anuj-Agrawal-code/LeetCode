class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = heights.length;

        for (int i = 0; i < n - 1; i++) {
            int maxi = i;
            int j = i + 1;
            while (j < n) {
                if (heights[maxi] < heights[j])
                    maxi = j;
                j++;
            }
            int t = heights[i];
            heights[i] = heights[maxi];
            heights[maxi] = t;

            String s = names[i];
            names[i] = names[maxi];
            names[maxi] = s; 
        }
        return names;
    }
}