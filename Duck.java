class DuckNumber {

    static boolean isDuck(int num) {

        // Leading zero is not possible in int, so just check for digit 0
        while (num > 0) {
            if (num % 10 == 0)
                return true;
            num /= 10;
        }
        return false;
    }

    public static void main(String[] args) {
        int num = 1023;

        if (isDuck(num))
            System.out.println(num + " is a Duck Number");
        else
            System.out.println(num + " is NOT a Duck Number");
    }
}
