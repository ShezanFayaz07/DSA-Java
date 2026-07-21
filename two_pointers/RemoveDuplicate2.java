// LeetCode 80

class RemoveDuplicateIISolution {

    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 1;
        int k = 1;

        if(nums.length<3){
            return nums.length;
        }

        if (i == 0) {
            nums[i + 1] = nums[j];
            i++;
            j++;
            k++;
        }

        while (j < nums.length) {
            if(nums[i] == nums[j] && nums[i] == nums[i - 1]) {
                j++;
            }
            else if (nums[i] == nums[j] && nums[i] != nums[i - 1]) {
                nums[i + 1] = nums[j];
                i++;
                j++;
                k++;
            }
            else if (nums[i] != nums[j]) {
                nums[i + 1] = nums[j];
                i++;
                j++;
                k++;
            } 
        }
        return k;
    }
}
