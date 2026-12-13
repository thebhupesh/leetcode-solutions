class Solution {
    public void computePrime(boolean[] isComposite, int n) {
        for(int i=2; i*i<=n; i++) {
            if(!isComposite[i]) {
                for(int j=i; i*j<=n; j++) isComposite[i*j] = true;
            }
        }
    }

    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] isComposite = new boolean[n+1];
        isComposite[0] = true;
        isComposite[1] = true;

        computePrime(isComposite,n);

        for(int i=2; i<=n/2; i++) {
            if(!isComposite[i] && !isComposite[n-i]) res.add(new ArrayList<>(List.of(i,n-i)));
        }

        return res;
    }
}