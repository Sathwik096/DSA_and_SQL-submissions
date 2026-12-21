class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer> st = new ArrayDeque<>();
        int[] res = new int[nums.length];
        int n = nums.length;
        for(int i = (2*n-1) ; i>=0 ; i--){
            int ind = i%n;
            while(!st.isEmpty() && st.peek() <= nums[ind])
                st.pop();
            if(ind < nums.length){
                if(st.isEmpty())
                    res[ind] = -1;
                else
                    res[ind] = st.peek();
            }
            st.push(nums[ind]);
        }
        return res;
    }
}