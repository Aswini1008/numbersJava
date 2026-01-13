class Fascinating {

    public static boolean isFascinating(int n) {

        // Step 1: Create concatenated number
        int num = n * 1000000 + (n * 2) * 1000 + (n * 3);

        boolean[] visited = new boolean[10];

        // Step 2: Extract digits
        while (num > 0) {
            int digit = num % 10;

            // Step 3: Check zero or repetition
            if (digit == 0 || visited[digit]) {
                return false;
            }

            visited[digit] = true;
            num /= 10;
        }

        return true;
    }

    public static void main(String[] args) {
        int n = 192;

        if (isFascinating(n))
            System.out.println("Fascinating Number");
        else
            System.out.println("Not Fascinating Number");
    }
}
