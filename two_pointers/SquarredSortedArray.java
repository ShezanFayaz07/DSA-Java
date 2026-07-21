// LeetCode 977

class SquarredArraySolution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0;
        int right =  nums.length - 1;
        int n = nums.length - 1;

        while(left <= right ) {
            int rightsqr = nums[right] * nums[right];
            int leftsqr = nums[left] * nums[left];

            if(leftsqr > rightsqr) {
                res[n--] = leftsqr;
                left++;
            } 
            else{
                res[n--] = rightsqr;
                right--;
            }
        }
        return res;
    }
}