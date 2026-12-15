class Solution {
    public boolean isPowerOfThree(int n) {
        for(int i=0;i<n;i++){
            long power = (long)Math.pow(3,i);
            if(power == n) return true;
            if(power>n) break;
        }
        return false;
    }
}