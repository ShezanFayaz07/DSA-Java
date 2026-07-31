// LeetCode 76

import java.util.HashMap;


class MinWindowSubstringSolution {
    public String minWindow(String s, String t) {
        int low = 0;
        int minLength = Integer.MAX_VALUE;
        int formed = 0;
        int start = 0;

        if (s.length() < t.length()) {
            return "";
        }

        HashMap<Character , Integer> need = new HashMap<>();
        HashMap<Character , Integer> have = new HashMap<>();
        for(char c : t.toCharArray()){
            need.put(c , need.getOrDefault(c, 0) + 1);
        }
        int required = need.size();

        for(int high = 0; high < s.length(); high++){
            char c = s.charAt(high);
            have.put(c , have.getOrDefault(c, 0) + 1);


            if(need.containsKey(c) && have.get(c).intValue() == need.get(c).intValue() ){
                formed++;
            }

            while(formed == required ){
                if(high - low + 1  < minLength){
                    minLength = high - low + 1;
                    start = low;
                }

                char leftChar = s.charAt(low);
                have.put(leftChar, have.get(leftChar) - 1);

                if(need.containsKey(leftChar) && have.get(leftChar).intValue() < need.get(leftChar).intValue() ){
                formed--;
            }

            low++;

            }

        }

        if(minLength == Integer.MAX_VALUE){
            return "";
        }
        else{
            return s.substring(start ,start + minLength);
        }
    }
}