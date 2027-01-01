class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        //let's first calculate the lcm and gcd
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);

        long low = 1;
        long high = 2_000_000_000L;

        while(low < high){
            long mid = low + (high-low)/2;
            long countUglyNumber = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;
            if(countUglyNumber >= n){
                high = mid;
            }
            else {
                low = mid+1;
            }
        }

        return (int)low;
    }

    public long lcm(long x, long y){
        return (x * y) / gcd(x,y);
    }

    public long gcd(long x, long y){
        while(x % y != 0){
            long rem = x % y;
            x = y;
            y = rem;
        }
        return y;
    }
}