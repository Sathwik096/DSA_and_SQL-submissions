class Solution {
    public static int[] nse(int[] arr){
        Deque<Integer> st = new ArrayDeque<>();
        int[] next = new int[arr.length];
        for(int i = arr.length-1 ; i>=0 ; i--){
            while(!st.isEmpty() && arr[i] <= arr[st.peek()])
                st.pop();
            if(st.isEmpty())
                next[i] = arr.length;
            else
                next[i] = st.peek();
            st.push(i);
        }
        return next;
    }
    public static int[] pse(int[] arr){
        Deque<Integer> st = new ArrayDeque<>();
        int[] prev = new int[arr.length];
        for(int i = 0 ; i<arr.length ; i++){
            while(!st.isEmpty() && arr[i] < arr[st.peek()])
                st.pop();
            if(st.isEmpty())
                prev[i] = -1;
            else
                prev[i] = st.peek();
            st.push(i);
        }
        return prev;
    }
    public static long sumSubarrayMins(int[] arr) {
        int MOD = 1000000007;
        int[] next = nse(arr);
        int[] prev = pse(arr);
        long res = 0;
        for(int i = 0; i < arr.length ; i++){
            int l = i - prev[i];
            int r = next[i] - i;
            long num = l * r;
            res = res + (num*arr[i]);
        }
        return res;
    }
    public static int[] nge(int[] arr){
        Deque<Integer> st = new ArrayDeque<>();
        int[] next = new int[arr.length];
        for(int i = arr.length-1 ; i>=0 ; i--){
            while(!st.isEmpty() && arr[i] >= arr[st.peek()])
                st.pop();
            if(st.isEmpty())
                next[i] = arr.length;
            else
                next[i] = st.peek();
            st.push(i);
        }
        return next;
    }
    public static int[] pge(int[] arr){
        Deque<Integer> st = new ArrayDeque<>();
        int[] prev = new int[arr.length];
        for(int i = 0 ; i<arr.length ; i++){
            while(!st.isEmpty() && arr[i] > arr[st.peek()])
                st.pop();
            if(st.isEmpty())
                prev[i] = -1;
            else
                prev[i] = st.peek();
            st.push(i);
        }
        return prev;
    }
    public static long sumSubarrayMaxs(int[] arr) {
        int MOD = 1000000007;
        int[] next = nge(arr);
        int[] prev = pge(arr);
        long res = 0;
        for(int i = 0; i < arr.length ; i++){
            int l = i - prev[i];
            int r = next[i] - i;
            long num = l * r;
            res = res + (num * arr[i]);
        }
        return res;
    }
    public long subArrayRanges(int[] nums) {
        long min = sumSubarrayMins(nums);
        long max = sumSubarrayMaxs(nums);
        return max - min ;
    }
}