class Solution {
    public boolean lemonadeChange(int[] bills) {
        int f=0,t=0;
        for(int i=0;i<bills.length;i++)
        {
            if(bills[i]==5)
            {
                f++;
                continue;
            }
            else if(bills[i]==10)
            {
                if(f>0)
                {
                    f--;
                    t++;
                    continue;
                }
                else return false;
            }
            else
            {
                if(t>0 && f>0)
                {
                    t--;
                    f--;
                    continue;
                }
                else if(f>2)
                {
                    f--;
                    f--;
                    f--;
                    continue;
                }
                else return false;
            }
        }
        return true;
    }
}