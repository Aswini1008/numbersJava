class TechNumber{
   
       public static int pow(int num){
        int power = 1 ;
        for(int i = 1 ; i<=num;i++){
            power*=10;
        }
        return power ; 
       }
       
       public static boolean isTechNumber(int num){
               int original = num;

               int count = 0 ;
        while(num>0){
            count++;
            num/=10;
        }
       

    int half = count/2;
    int power=pow(half);
    int first = original / power ;
    int second = original % power ;
    int sum = first+second;
    return sum*sum==original;
}
public static void main(String[] args) {
        int num = 2025;

        if (isTechNumber(num))
            System.out.println("Tech Number");
        else
            System.out.println("Not a Tech Number");
    }

}