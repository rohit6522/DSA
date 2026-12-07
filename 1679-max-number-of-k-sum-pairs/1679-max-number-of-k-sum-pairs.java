class Solution {
    public int maxOperations(int[] nums, int k) {
        int n = nums.length;
        int start = 0;
        int end = n-1;

        int count=0;
        Arrays.sort(nums);

        while(start < end){
            int sum = nums[start] + nums[end];
            if(sum==k){
                count++;
                start++;
                end--;
            }else if(sum < k){
                start++;
            }else{
                end--;
            }
               
        }
        return count;
    }
}