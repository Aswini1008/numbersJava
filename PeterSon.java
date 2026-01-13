class Main {

    // Method to find factorial
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Method to check Peterson number
    public static boolean isPeterson(int num) {
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        int num = 145;

        if (isPeterson(num))
            System.out.println(num + " is a Peterson Number");
        else
            System.out.println(num + " is NOT a Peterson Number");
    }
}
