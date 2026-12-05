class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();


        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            
            if(st.length() > 0){
                char last = st.charAt(st.length()-1);

                if (Math.abs(ch - last) == 1 || Math.abs(ch - last) == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(ch);
        }
        
        return st.toString();

    }
}