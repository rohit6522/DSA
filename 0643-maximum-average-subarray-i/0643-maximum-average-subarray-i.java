class Solution {
    public double findMaxAverage(int[] nums, int k) {

        // bruit force approach

        int n = nums.length;

        // double ans = Double.NEGATIVE_INFINITY;

        // for(int i=0;i<=n-k;i++){
        //     int sum=0;
        //     for(int j=i;j<i+k;j++){
        //         sum+=nums[j];
        //     }
        //         double avg = (double)sum / k;
        //         ans = Math.max(ans,avg);
        // }
        // return ans;

        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }

        int maxSum = sum;

        for(int i=k;i<n;i++){
            sum = sum- nums[i-k];
            sum+= nums[i];
            maxSum=Math.max(maxSum,sum);
        }

        return (double)maxSum/k;
    }
}
