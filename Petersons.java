class Petersons{
    public static int fac(int num ){
        int fact = 1 ;
        for(int i = 1 ; i <=num ;i++){
            fact*=i;

        }
        return fact;
    }
    public static void main(String[] args){
        int sum = 0 ;
    int num = 145;
    while(num>0){
        int dig = num%10;
        sum+=fac(dig);
        num/=10;
    }
    System.out.print(sum);

    }
}