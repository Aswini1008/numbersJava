class NeonNumber {

    static boolean isNeon(int num) {
        int square = num * num;
        int sum = 0;

        // Find sum of digits of square
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        return sum == num;
    }

    public static void main(String[] args) {
        int num = 9;

        if (isNeon(num))
            System.out.println(num + " is a Neon Number");
        else
            System.out.println(num + " is NOT a Neon Number");
    }
}
