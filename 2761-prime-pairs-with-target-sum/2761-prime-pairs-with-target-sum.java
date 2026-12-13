class Solution {
    public void computePrime(boolean[] notPrimes, int n) {
        for(int i=2; i*i<=n; i++) {
            if(!notPrimes[i]) {
                for(int j=2; i*j<=n; j++) notPrimes[i*j] = true;
            }
        }
    }

    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] notPrimes = new boolean[n+1];
        notPrimes[0] = true;
        notPrimes[1] = true;

        computePrime(notPrimes,n);

        for(int i=2; i<=n/2; i++) {
            if(!notPrimes[i] && !notPrimes[n-i]) res.add(new ArrayList<>(List.of(i,n-i)));
        }

        return res;
    }
}