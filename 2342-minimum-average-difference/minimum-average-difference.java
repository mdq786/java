class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        // total sum
        for(int i=0;i<n;i++){
            sum += nums[i];
        }
        long left_sum = 0;
        long right_sum = 0;
        long  result = Long.MAX_VALUE;
        int idx = -1;

        for(int i=0;i<n;i++){
            left_sum += nums[i];  // cumulative sum niklte rahega
            right_sum = sum - left_sum;  // sum = ls + rs
            int n1 = i+1; // no of element nikale
            int n2 = n - n1; // n = n1+n2
            long left_avg = left_sum/n1;
            long right_avg = (i==n-1)?0:right_sum/n2;
            long diff = Math.abs(left_avg - right_avg);
            if(result > diff){
                result = diff;
                idx = i;
            }
        }
        return idx;
    }
}