class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0, right = k, sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }

        int res = sum;
        
        while(right < nums.length){
            sum = sum + nums[right] - nums[left];
            res = Math.max(sum, res);
            right++; left++;
        }

        return (double) res/k;
    }
}