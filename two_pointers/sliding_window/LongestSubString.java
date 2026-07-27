// GFG
// https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int longestKSubstr(String s, int k) {
        int n = s.length();
        int low = 0;
        int res = -1;
        Map<Character, Integer> freq = new HashMap<>();
        for (int high = 0; high < n; high++) {
            char ch = s.charAt(high);
            freq.put(ch , freq.getOrDefault(ch, 0) + 1);
            while(freq.size() > k) {
                char leftChar = s.charAt(low);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if(freq.get(leftChar) == 0) {
                    freq.remove(leftChar);
                }
                low++;
            }
            if(freq.size() == k) {
                res = Math.max(res , high - low + 1);
            }
        }
        return res;
    }
}