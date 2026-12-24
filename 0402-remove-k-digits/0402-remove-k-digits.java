class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> st = new ArrayDeque<>();
        for(char ch : num.toCharArray()){
            while(!st.isEmpty() && (k > 0) &&  (ch < st.peek())){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k > 0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        if(st.isEmpty())
            return "0";
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty())
            sb.append(st.pop());
        while(sb.length() > 0 && sb.charAt(sb.length()-1)=='0')
            sb.deleteCharAt(sb.length()-1);
        if(sb.length() == 0 )
            return "0";
        return (sb.reverse()).toString();
    }
}