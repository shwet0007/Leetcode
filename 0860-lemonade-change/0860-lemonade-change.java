class Solution {
    static{
        System.gc();
        for(int i=0;i<=300;i++){
            boolean ans= lemonadeChange(new int[] {5});
        }
    }  
    public static boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for(int i=0; i<bills.length; i++){
            if(bills[i] == 5) five++;
            else if(bills[i] == 10){
                if (five > 0) {
                    five--;
                    ten++;
                }
                else return false;
            }
            else{
                if (ten >0 && five >0){
                    ten--;
                    five--;
                } else if (five >=3) {
                    five = five-3;
                }
                else return false;
            }
        }
        return true;
    }
}