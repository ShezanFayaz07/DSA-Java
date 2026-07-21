// GFG 
// https://www.geeksforgeeks.org/problems/count-triplets-with-sum-smaller-than-x5549/1

import java.util.*;

class ThreeSumSmallerSolution {

    public int countTriplets(int sum, int arr[]) {
        Arrays.sort(arr);
        int count = 0;
        for (int i = 0; i < arr.length - 2; i++) {

            int left = i + 1;
            int right = arr.length - 1;
            int Sum = sum;

            while (left < right) {
                int S = arr[left] + arr[right] + arr[i];
                if (S < Sum) {
                    count += right - left;
                    left++;

                } else {
                    right--;
                }
            }

        }
        return count;
    }
}
