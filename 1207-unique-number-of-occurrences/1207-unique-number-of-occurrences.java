class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;

        HashMap<Integer,Integer> freq = new HashMap<>();
        HashSet<Integer> seen = new HashSet<>();

        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

       for(int count:freq.values()){
        if(seen.contains(count)){
            return false;
        }
        seen.add(count);
       }

       return true;
    }
}


