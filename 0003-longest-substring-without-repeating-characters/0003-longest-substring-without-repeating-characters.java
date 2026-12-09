class Solution {
    public int lengthOfLongestSubstring(String s) {

       int n = s.length();
        int max = 0;

       for(int i=0;i<n;i++){

            HashSet<Character> ans = new HashSet<>();
            for(int j=i;j<n;j++){
                char ch = s.charAt(j);

                if(ans.contains(ch)){
                    break;
                }
                ans.add(ch);
                int len = j-i+1;
                if(len > max){
                     max = len;
                }
            }
       }
return max;

    }
}