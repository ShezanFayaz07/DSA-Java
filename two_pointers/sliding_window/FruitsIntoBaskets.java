// Leetcode 904

import java.util.HashMap;
import java.util.Map;

class FruitsIntoBasketsSolution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int low = 0;
        int res = 0;
        Map<Integer , Integer> freq = new HashMap<>();
        for(int high = 0; high < n ; high++){
            int num = fruits[high];
            freq.put(num , freq.getOrDefault(num , 0) + 1);
            while(freq.size() > 2){
                int leftNum = fruits[low];
                freq.put(leftNum , freq.get(leftNum) - 1);
                if(freq.get(leftNum) == 0){
                    freq.remove(leftNum);
                }
                low++;
            }
                res = Math.max(res , high - low +1);
            
        }
        return res;
    }
}