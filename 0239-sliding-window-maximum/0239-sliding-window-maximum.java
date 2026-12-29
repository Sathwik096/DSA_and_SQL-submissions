class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length-k+1];
        Deque<Integer> qu = new ArrayDeque<>();
        int i = 0 ,ind = 0;
        while(i < nums.length){
            if(!qu.isEmpty() && qu.peekFirst() <= (i-k))
                    qu.pollFirst();
            while(!qu.isEmpty() && nums[i] > nums[qu.peekLast()])
                qu.pollLast();
            qu.offerLast(i);
            if(i >= k-1){
                res[ind] = nums[qu.peekFirst()];
                ind++;
            }
            i++;     
        }
        return res;
    }
}