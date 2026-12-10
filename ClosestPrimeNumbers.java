class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] prime = new boolean[right + 1];

        Arrays.fill(prime, true);

        prime[0] = false;

        if (right >= 1) {
            prime[1] = false;
        }

        for (int i = 2; i * i <= right; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    prime[j] = false;
                }
            }
        }

        int first = -1;
        int second = -1;
        int minDifference = Integer.MAX_VALUE;

        int previous = -1;

        for (int i = Math.max(2, left); i <= right; i++) {
            if (prime[i]) {

                if (previous != -1 && i - previous < minDifference) {
                    minDifference = i - previous;

                    first = previous;
                    second = i;
                }

                previous = i;
            }
        }

        return new int[]{first, second};
    }
}