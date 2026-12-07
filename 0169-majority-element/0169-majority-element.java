class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;

        // ####### this is brute force 

        // for(int i=0;i<n;i++){
        //     int count = 0;
        //     for(int j=0;j<n;j++){
        //         if(nums[i] == nums[j]){
        //             count++;
        //         }
        //     }
        //     int a = n/2;
        //     if(count > a){
        //         return nums[i];
        //     }
        // }
        // return -1;

       HashMap<Integer,Integer> freq = new HashMap<>();
       for(int i:nums){
        freq.put(i,freq.getOrDefault(i,0)+1);
       }

       int a = n/2;
       for(int i=0;i<n;i++){
        if(freq.get(nums[i]) > a){
            return nums[i];
        }
       }
       return -1;

    }
}