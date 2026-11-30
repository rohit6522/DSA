class Solution {
    public String reverseWords(String s) {

        // int n = s.length();
        // int i=0;
        // int j = s.length()-1;

        // while(i<j){
        //     if(i<)
        // }

        String[] words = s.trim().split("\\s+");

        StringBuilder ans = new StringBuilder();

        for(int i=words.length-1;i>=0;i--){
            ans.append(words[i]);

            if(i > 0){
            ans.append(" ");
            }
        }
        return ans.toString();
    }

}