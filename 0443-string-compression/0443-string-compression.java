class Solution {
    public int compress(char[] chars) {

        int n = chars.length;
        int i=0;
        int index = 0;

        while(i<n){
            char current = chars[i];
            int count=0;


            while(i<n && chars[i] ==  current){
                count++;
                i++;

            }
            chars[index++] = current;
            if(count>1){
                String s = String.valueOf(count);

                for(int j=0;j<s.length();j++){
                    chars[index++] = s.charAt(j);
                }
            }
            // 9876236489
        }
        return index;



        // int readIndex = 0;
        // int writeIndex = 0;

        // while(readIndex < chars.length){
        //     char currentChar=chars[readIndex];
        //     int count = 0;

        //     while(readIndex < chars.length && currentChar == chars[readIndex]){
        //         readIndex++;
        //         count++;
        //     }

        //     chars[writeIndex] = currentChar;
        //     writeIndex++;
        //     if(count > 1){
        //         String countStr = String.valueOf(count);
        //         for(char digit:countStr.toCharArray()){
        //             chars[writeIndex] = digit;
        //             writeIndex++;
        //         }
        //     }
        // }
        // return writeIndex;


    }
}