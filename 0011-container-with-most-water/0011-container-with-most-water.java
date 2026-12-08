class Solution {
    public int maxArea(int[] height) {
        int max = 0 , cur;
        int  l = 0 , r = height.length-1 ;
        while(l < r){
            cur = (r-l) * Math.min(height[l],height[r]);
            max = Math.max(max,cur);
            if( height[l] < height[r] )
                l++;
            else
                r--;
        }
        return max;
    }
}