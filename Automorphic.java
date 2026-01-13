class Main {

    public static boolean isAutomorphic(int num) {
        int square = num * num;
        int temp = num;

        while (temp > 0) {
            // Compare last digits
            if (temp % 10 != square % 10) {
                return false;
            }
            temp /= 10;
            square /= 10;
        }
        return true;
    }

    public static void main(String[] args) {
        int num = 25;

        if (isAutomorphic(num))
            System.out.println(num + " is an Automorphic Number");
        else
            System.out.println(num + " is NOT an Automorphic Number");
    }
}


square= n*n;
temp = n ;
while(n>0){
    if(square%10!=temp%10){
        return true ;
    }
    temp/=10;
    square/=10 ;
}