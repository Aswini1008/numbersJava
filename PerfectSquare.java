class Main {
    public static void main(String[] args) {

        int n = 100;
        boolean pr = false;

        for (int i = 1; i * i <= n; i++) {
            if (i * i == n) {
                pr = true;
                break;
            }
        }

        System.out.println(pr);
    }
}
