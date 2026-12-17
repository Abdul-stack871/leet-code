// Last updated: 12/17/2026, 9:52:24 AM
1class Solution {
2    public int longestArithmetic(int[] nums) {
3        int n = nums.length;
4        if (n <= 2) return n;
5
6        int[] d = new int[n];
7        for (int i = 1; i < n; i++) {
8            d[i] = nums[i] - nums[i - 1];
9        }
10
11        int[] f = new int[n];
12        int[] g = new int[n];
13        java.util.Arrays.fill(f, 2);
14        java.util.Arrays.fill(g, 2);
15        f[0] = 1;
16        g[n - 1] = 1;
17
18        int ans = 2;
19        for (int i = 2; i < n; i++) {
20            if (d[i] == d[i - 1]) {
21                f[i] = f[i - 1] + 1;
22            }
23            ans = Math.max(ans, f[i]);
24        }
25
26        for (int i = n - 3; i >= 0; i--) {
27            if (d[i + 1] == d[i + 2]) {
28                g[i] = g[i + 1] + 1;
29            }
30            ans = Math.max(ans, g[i]);
31        }
32
33        if (ans == n) return ans;
34
35        for (int i = 0; i < n; i++) {
36            if (i > 0) {
37                ans = Math.max(ans, f[i - 1] + 1);
38            }
39            if (i + 1 < n) {
40                ans = Math.max(ans, g[i + 1] + 1);
41            }
42            if (i > 0 && i + 1 < n) {
43                long span = (long) nums[i + 1] - (long) nums[i - 1];
44                if (span % 2 == 0) {
45                    long diff = span / 2;
46                    int left = (i > 1 && d[i - 1] == diff) ? f[i - 1] : 1;
47                    int right = (i + 2 < n && d[i + 2] == diff) ? g[i + 1] : 1;
48                    ans = Math.max(ans, left + right + 1);
49                }
50            }
51        }
52
53        return ans;
54    }
55}