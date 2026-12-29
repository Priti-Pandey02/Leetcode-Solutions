class Solution {
    public int maxSubArray(int[] nums) {
        int rSum = 0;
        int max = nums[0];

        for(int i=0;i<nums.length;i++){
            rSum += nums[i];
            if(max<rSum){
                max = rSum;
            }

            if(rSum<0){
                rSum=0;
            }
        }
        return max;
    }
}