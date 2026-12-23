class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        for(int i = 0; i < bills.length; i++){
            int n = bills[i];
            if(n == 5){
                five++;
            }
            else if(n==10){
                ten++;
                if(five > 0){
                    five--;
                }
                else{
                    return false;
                }
            }
            else{
                if(ten > 0 ){
                    ten--;
                    if (five > 0){
                        five--;
                    }
                    else{
                        return false;
                    }
                }
                else if(five>2){
                    five-=3;
                }
                else{
                    return false;
                }

            }
        } 
        return true;      
    }
}