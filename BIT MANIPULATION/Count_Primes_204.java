// BETTER CODE

    class Solution {
        public int countPrimes(int n) {
            int ans = 0;
            if(n<=2){
                return 0;
            }
            int[] isPrime = new int[n+1];
            for(int i=2; i<n; i++){
                isPrime[i] = 1;
            }

            for(int i=2; i < n; i++){
                if(isPrime[i]==1){
                    for(int j = 2*i; j<n; j+=i){
                        isPrime[j] = 0;
                    }
                }
            }

            for(int i=2; i<n+1; i++){
                if(isPrime[i]==1){
                    ans++;
                }
            }

            return ans;
        }
    }



// BEST CODE

    class Solution {
        public int countPrimes(int n) {
            int ans = 0;
            if(n<=2){
                return 0;
            }
            int[] isPrime = new int[n+1];
            for(int i=2; i<n; i++){
                isPrime[i] = 1;
            }

            for(int i=2; i*i < n; i++){
                if(isPrime[i]==1){
                    for(int j = i*i; j<n; j+=i){
                        isPrime[j] = 0;
                    }
                }
            }

            for(int i=2; i<n+1; i++){
                if(isPrime[i]==1){
                    ans++;
                }
            }

            return ans;
        }
    }
