class TwinPrime {

    static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    static boolean isTwinPrime(int a, int b) {
        if (isPrime(a) && isPrime(b)) {
            if (a - b == 2 || b - a == 2)
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int a = 11;
        int b = 13;

        if (isTwinPrime(a, b))
            System.out.println(a + " and " + b + " are Twin Primes");
        else
            System.out.println(a + " and " + b + " are NOT Twin Primes");
    }
}
