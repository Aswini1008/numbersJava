class Sunny {
    public static boolean sq(int num){
        
        for(int i = 1 ; i*i<=num ;i++){
            if(i*i==num){
             return true;

            }
     

        }
           return false ;
    }
    public static void main(String [] args){
        int num = 8 ; 
       int next = num +1 ;
       if(sq(next)){
        System.out.print("true");
       }
        
    }
}