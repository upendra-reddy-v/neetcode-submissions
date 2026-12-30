class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int left = 0 , right = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0 ; i < right; i++){
            for(int j = i+1; j<right; j++){
                if(nums[j] < nums[i]){
                    nums[i] = nums[i]+nums[j];
                    nums[j] = nums[i] - nums[j];
                    nums[i] = nums[i] - nums[j];
                }
            }
        }
        for(int i = 0; i< nums.length; i++){
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            left = i+1;
            right = nums.length-1;
            while(left < right){
                int tempSum = nums[i]+nums[left]+nums[right];
                if(tempSum > 0){
                    right --;
                }
                else if(tempSum < 0){
                    left ++;
                }
                else{
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                }
            }
        }
        return result;
    }
}
