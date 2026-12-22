// Last updated: 12/22/2026, 9:21:44 AM
1import java.util.Arrays;
2
3class Solution {
4    public int minDeletion(String s, int k) {
5        int[] freq = new int[26];
6        for (int i = 0; i < s.length(); i++) {
7            freq[s.charAt(i) - 'a']++;
8        }
9
10        int distinct = 0;
11        for (int f : freq) {
12            if (f > 0) distinct++;
13        }
14
15        if (distinct <= k) {
16            return 0;
17        }
18
19        int[] counts = new int[distinct];
20        int idx = 0;
21        for (int f : freq) {
22            if (f > 0) counts[idx++] = f;
23        }
24
25        Arrays.sort(counts);
26
27        int toRemove = distinct - k;
28        int deletions = 0;
29        for (int i = 0; i < toRemove; i++) {
30            deletions += counts[i];
31        }
32
33        return deletions;
34    }
35}