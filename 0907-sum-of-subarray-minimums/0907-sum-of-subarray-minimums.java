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
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1000000007;
        int[] next = nse(arr);
        int[] prev = pse(arr);
        long res = 0;
        for(int i = 0; i < arr.length ; i++){
            int l = i - prev[i];
            int r = next[i] - i;
            long num = (l * r) % MOD;
            res = (res + (num*arr[i])%MOD)%MOD;
        }
        return (int)res;
    }
}