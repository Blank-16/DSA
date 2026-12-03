class Solution {
    double binarySearch(int[] a , int[] b) {
        int l = 0, r = a.length;
        int half = (a.length + b.length + 1) / 2;

        while(l <= r) {
            int i = (l + r) / 2, j = half - i;
            
            int x = i == 0 ? Integer.MIN_VALUE : a[i-1];
            int y = i == a.length ? Integer.MAX_VALUE : a[i];
            int u = j == 0 ? Integer.MIN_VALUE : b[j-1];
            int v = j == b.length ? Integer.MAX_VALUE : b[j];

            if( x <= v && u <= y) {
                return (a.length + b.length) % 2 == 1
                    ? Math.max(x, u) 
                    : ((double) Math.max(x, u) + Math.min(y, v)) / 2;
            } 

            if(x > v) r = i - 1;
            else l = i + 1;
        }
        return 0;
    }
    public double findMedianSortedArrays(int[] a , int[] b) {
        if(a.length > b.length) return findMedianSortedArrays(b, a);
        return binarySearch(a, b);
    }
}