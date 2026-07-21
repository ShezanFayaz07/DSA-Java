// LeetCode 16

import java.util.*; 

class ThreeSumClosestSolution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int S = nums[0] + nums[1] + nums[2];
        int diff = Math.abs(target - S);
        int maxdiff = diff;
        int finalSum = S;
        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;
            int Sum = target;

            while (left < right) {
                S = nums[left] + nums[right] + nums[i];

                if (Sum == S) {
                    return Sum;
                } else if (S < Sum) {
                    diff = Sum - S;

                    if (maxdiff > diff) {
                        maxdiff = diff;
                        finalSum = S;

                    }
                    left++;

                } else {

                    diff = S - Sum;
                    if (maxdiff > diff) {
                        maxdiff = diff;
                        finalSum = S;
                    }
                    right--;
                }
            }

        }
        return finalSum;
    }
}