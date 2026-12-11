class Solution {
    public boolean isAnagram(String s, String t) {

        // if(s.length() != t.length()){
        //     return false;
        // }

        // char[] s1 = s.toCharArray();
        // char[] t1 = t.toCharArray();

        // Arrays.sort(s1);
        // Arrays.sort(t1);

        // for(int i=0;i<s1.length;i++){
        //     if(s1[i] != t1[i]){
        //         return false;
        //     }
        // }
        // return true;


        // by hashMap

        HashMap<Character, Integer> freq = new HashMap<>();


        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);

            freq.put(ch,freq.getOrDefault(ch,0)-1);
        }

        for(int val:freq.values()){
            if(val != 0){
                return false;
            }
        }
        return true;
    }
}