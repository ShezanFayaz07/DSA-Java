//LeetCode 167

class TwoSumSolution {                         
    public int[] twoSum(int[] numbers, int target) {
        int arr[] = {-1,-1};
        int i = 0;
        int j = numbers.length-1;
        while(i < j){
            if (numbers[i] + numbers[j] == target){
                arr[0] = i+1;
                arr[1] = j+1;
                return arr;
            }
            else if(numbers[i] + numbers[j] > target){
                j--;
            }
            else{
                i++;
            }
        }
        return arr;
    }
}
