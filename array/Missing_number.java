class Solution {
    public int missingNumber(int[] nums) {
      int n=nums.length;
      int eS=n*(n+1)/2;
      int aS=0;
      for(int i=0;i<nums.length;i++){
      aS=aS+nums[i];

      }  
      return eS-aS;
    }
}