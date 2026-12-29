class Solution {
    public boolean isPerfectSquare(int num) {
        long s=0;
        long e=num;
        while(s<=e){
            long  mid=s+(e-s)/2;
            long  sqt=mid*mid;
            if(sqt==num){
                return true;
            }else if (sqt >num){
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return false;
    }
}