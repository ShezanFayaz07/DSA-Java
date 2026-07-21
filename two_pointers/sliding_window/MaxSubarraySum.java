// GFG
// https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1

class MaxSubarraySumSolution {

    public int maxSubarraySum(int[] arr, int k) {
        int n = arr.length;
        int low = 0;
        int sum = 0;
        int high = k;
        if (n < k) {
            return 0;
        }
        for (int i = 0; i < high; i++) {
            sum += arr[i];
        }
        int maxSum = sum;
        while (high < n) {
            sum += arr[high] - arr[low];

            if (sum > maxSum) {
                maxSum = sum;
            }

            low++;
            high++;
        }
        return maxSum;
    }
}
