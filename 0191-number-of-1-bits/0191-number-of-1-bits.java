class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        int logValue = 32 - Integer.numberOfLeadingZeros(n);
        for(int i = 0 ; i < logValue ; i++ ){
            if((n & (1 << i)) != 0)
                count++;
        }
        return count;
    }
}