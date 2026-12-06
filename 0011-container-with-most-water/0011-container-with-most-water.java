class Solution {
    public int maxArea(int[] height) {

    int n = height.length;
    int area = 0;
    int ans = 0;

    // for(int i=0;i<n;i++){
    //     for(int j=i+1;j<n;j++){
    //         int width = j-i;
    //         int minHeight = Math.min(height[i],height[j]);
    //         area = width * minHeight;
    //         ans = Math.max(ans,area);

    //     }
    // }


       int start = 0;
       int end = n-1;

       while(start<=end){
            int width = end-start;
            int minHeight = Math.min(height[start],height[end]);
            area = width * minHeight;
            ans = Math.max(ans,area);

            if(height[start] < height[end]){
                start++;
            }else{
                end--;
            }
       }


       return ans;
    }
}