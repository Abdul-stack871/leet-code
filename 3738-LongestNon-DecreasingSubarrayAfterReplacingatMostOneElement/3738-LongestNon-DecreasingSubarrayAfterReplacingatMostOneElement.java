// Last updated: 12/16/2026, 9:37:10 AM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4        int ans = 1, pre = 0;
5        int l = 0;
6        
7        while (l < n) {
8            int r = l;
9            while (r + 1 < n && nums[r] <= nums[r + 1]) {
10                r++;
11            }
12            
13            int len = r - l + 1;
14            ans = Math.max(ans, Math.min(n, len + 1));
15            
16            if (l > 0 && (pre == 1 || len == 1 || nums[l - 2] <= nums[l] || nums[l - 1] <= nums[l + 1])) {
17                ans = Math.max(ans, pre + len);
18            }
19            
20            pre = len;
21            l = r + 1;
22        }
23        
24        return ans;
25    }
26}