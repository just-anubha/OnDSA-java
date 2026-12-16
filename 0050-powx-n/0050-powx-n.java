
class Solution {
    public double myPow(double x, int n) {

        long N = n;

        if (N == 0) {
            return 1;
        }

        else if (N < 0) {
            N = -N;
            return 1.0 / myPow(x, N);
        }

        else if (N % 2 == 0) {
            double half = myPow(x, N / 2);
            return half * half;
        }

        else {
            return x * myPow(x, N - 1);
        }
    }

    public double myPow(double x, long n) {

        if (n == 0) {
            return 1;
        }

        double half = myPow(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        else {
            return x * half * half;
        }
    }
}
