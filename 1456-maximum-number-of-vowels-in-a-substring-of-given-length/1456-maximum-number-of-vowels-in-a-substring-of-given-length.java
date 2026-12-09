class Solution {
    public int maxVowels(String s, int k) {

        // bruit force

        // int n = s.length();
        // int max = 0;
        // for(int i=0;i<=n-k;i++){
        //     int count = 0;
        //     for(int j=i;j<i+k;j++){
        //         char ch = s.charAt(j);

        //         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
        //             count++;
        //         }
        //     }

        //     max = Math.max(max,count);
        // }
        // return max;
         

        int n = s.length();
        int count = 0;

        for(int i=0;i<k;i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
                count++;
            }
        }

        int max = count;

        for(int i=k;i<n;i++){
            char remove = s.charAt(i-k);
            char add = s.charAt(i);

            if(remove == 'a' || remove == 'e' || remove == 'i' || remove == 'o' || remove == 'u' ){
                count--;
            }

            if(add == 'a' || add == 'e' || add == 'i' || add == 'o' || add == 'u' ){
                count++;
            }

            max = Math.max(max,count);
        }

        return max;
    }
}