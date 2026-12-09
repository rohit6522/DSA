class Solution {
        public int removeDuplicates(int[] nums) {

            HashMap<Integer,Integer> freq = new HashMap<>();
            int n = nums.length;

                int count = 0;
            for(int num:nums){
                if(!freq.containsKey(num)){
                    freq.put(num,1);
                    nums[count] = num;
                    count++;

                }
            }
            return count;
        }
}