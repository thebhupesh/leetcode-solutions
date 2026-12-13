class Solution {
    public boolean isPrime(int n) {
        for(int i=2; i*i<=n; i++) {
            if(n%i == 0) return false;
        }

        return true;
    }

    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> res = new ArrayList<>();

        for(int i=2; i<=n/2; i++) {
            if(isPrime(i) && isPrime(n-i)) res.add(new ArrayList<>(List.of(i,n-i)));
        }

        return res;
    }
}