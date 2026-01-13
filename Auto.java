class Auto{
    public static void main(String[] args){
         int num = 5 ;
        while(num>0){
       
        int sq = num * num ;
        if(num%10==sq%10){
            System.out.println("true");
        }
        num/=10;
        sq/=10;


        }
    }
}