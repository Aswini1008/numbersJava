class Main {

    // Method to check prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false;

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    // Method to print alternate prime numbers
    public static void printAlternatePrimes(int limit) {
        int count = 0;

for(int i = 2 ; i <=limit ; i++){
    if(isPrime(i)){
        if(count%2==0){
            System.out.print(i);
        }
        count ++;
    }
}
    }

    public static void main(String[] args) {
        int limit = 50;
        printAlternatePrimes(limit);
    }
}
