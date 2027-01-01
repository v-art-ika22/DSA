class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        
        long max = Long.MIN_VALUE;
        int start=0;
        int end=k-1;
        long[] prefix = new long[nums.length];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=(long)nums[i]+prefix[i-1];
        }
        while(start<k){
            long currentSum = 0;
            for(int i=start;i+k-1<nums.length;i+=k){
                end =i+k-1;
                long sum = prefix[end]-(i>0?prefix[i-1]:0);
                currentSum = Math.max(sum,currentSum+sum);
                max = Math.max(currentSum,max);
            }
              
            start=start+1;
            
        
        }
        return max;
    }
}