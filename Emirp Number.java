class Emirp {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        int n = 13;
        int rev = 0, temp = n;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        if (n != rev && isPrime(n) && isPrime(rev))
            System.out.println("Emirp Number");
        else
            System.out.println("Not Emirp");
    }
}
