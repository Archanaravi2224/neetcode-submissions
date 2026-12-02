class Solution {
    public boolean hasDuplicate(int[] nums) {
        int d=0;
       for(int i=0;i<nums.length;i++){
        for(int j=0;j<nums.length;j++){
            if((nums[i]==nums[j])&&(i!=j)){
                 d++;
            }   
        }
        if(d>0){
            return true;
        }
        d=0;
       }
       return false; 
    }
}