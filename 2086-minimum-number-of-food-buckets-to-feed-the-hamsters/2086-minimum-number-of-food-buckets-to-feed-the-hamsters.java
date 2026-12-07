class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buck = 0;
        for(int i = 0; i < n; i++){ 
            if(hamsters.charAt(i) != 'H') continue;
            if(i + 1 < n && hamsters.charAt(i+1) == '.') {
                ++buck;
                i += 2;
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                ++buck;
            } else {
                return -1;
            }
        }
        return buck;
    }
}