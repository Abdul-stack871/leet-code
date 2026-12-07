// Last updated: 12/7/2026, 8:41:07 AM
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        int hamster = 0;
4        int n = hamsters.length();
5        for (int i = 0; i < n; i++) {
6            if (hamsters.charAt(i) == 'H') {
7                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
8                    hamster++;
9                    i += 2;
10                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
11                    hamster++;
12                } else {
13                    return -1;
14                }
15            }
16        }
17        return hamster;
18    }
19}