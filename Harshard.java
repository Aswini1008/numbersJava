class HarshadNumber {

    static boolean isHarshad(int num) {
        int sum = 0;
        int temp = num;

        // Find sum of digits
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        // Check divisibility
        return num % sum == 0;
    }

    public static void main(String[] args) {
        int num = 18;

        if (isHarshad(num))
            System.out.println(num + " is a Harshad Number");
        else
            System.out.println(num + " is NOT a Harshad Number");
    }
}
