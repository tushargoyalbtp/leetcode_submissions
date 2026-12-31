class Solution {

    public int nthUglyNumber(int n) {
        // TreeSet<Long> uglyNumbersSet = new TreeSet<>(); // TreeSet to store potential ugly numbers
        // uglyNumbersSet.add(1L); // Start with 1, the first ugly number
        // // TreeSet automatically sorts elements in ascending order and does not
        // // allow duplicate entries, just like a HashSet in python

        // Long currentUgly = 1L;
        // for (int i = 0; i < n; i++) {
        //     currentUgly = uglyNumbersSet.pollFirst(); // Get the smallest number from the set and remove it

        //     // Insert the next potential ugly numbers into the set
        //     uglyNumbersSet.add(currentUgly * 2);
        //     uglyNumbersSet.add(currentUgly * 3);
        //     uglyNumbersSet.add(currentUgly * 5);
        // }

        // return currentUgly.intValue(); // Return the nth ugly number

        int[] dp = new int[n];

        dp[0] = 1;

        int p2 = 0;
        int p3 = 0;
        int p5 = 0;

        for(int i = 1; i < n; i++){


            int next2 = dp[p2] * 2;   // 1*2 = 2, 4
            int next3 = dp[p3] * 3;  // 1*3 = 3, 6
            int next5 = dp[p5] * 5;  // 1*5 = 5, 10


            int next = Math.min(next2, Math.min(next3, next5));

            dp[i] = next; // 4

            if(next == next2) {
                p2++;
            }

            if(next == next3) {
                p3++;
            }

            if(next == next5) {
                p5++;
            }

        }

        return dp[n-1];
    }
}