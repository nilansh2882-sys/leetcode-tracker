
class Solution {
    public int numPrimeArrangements(int n) {

        int MOD = 1000000007;
        int primeCount = 0;

        // Count prime numbers
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primeCount++;
            }
        }
        long primeFact = 1;

        for (int i = 2; i <= primeCount; i++) {
            primeFact = (primeFact * i) % MOD;
        }
        long nonPrimeFact = 1;
        int nonPrimeCount = n - primeCount;
        for (int i = 2; i <= nonPrimeCount; i++) {
            nonPrimeFact = (nonPrimeFact * i) % MOD;
        }

        return (int) ((primeFact * nonPrimeFact) % MOD);
    }
}
