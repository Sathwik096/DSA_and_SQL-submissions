class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            int j;
            for(j = i+1 ; j < (i + nums.length) ; j++){
                int ind = j % nums.length;
                if(nums[ind] > nums[i]){
                    res[i] = nums[ind];
                    break;
                }
            }
            if(j == (i + nums.length))
                res[i] = -1;
        }   
        return res;
    }
}