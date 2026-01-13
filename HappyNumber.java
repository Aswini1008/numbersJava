class HappyNumber {
    public sratic boolen isHappy(int num ){
        int slow = n ;
        int fast = n;
        do{
            slow=sumofArray(n);
            fast =sumofArray(sumofArray(n))
        }
        while(slow!=fast)
        {
            return false ;
        }
        return true ; 

    }
    public sratic boolen sumofArray(int n ){
        int sum = 0 ;
        while(n>0){
            int di = n%10;
            sum+=di*di;
            n /=10;
        }  
        return sum ;
          }
}