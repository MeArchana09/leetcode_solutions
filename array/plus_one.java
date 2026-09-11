class Solution {
    public int[] plusOne(int[] digits) {
        int j=digits.length;
        for(int i=j-1;i>=0;i--){
            if(digits[i]<9){
                digits[i]++;
                return  digits;
            }
           digits[i]=0;
        }
        int[] result= new int[j+1];
        result[0]=1;
        return result;
    }
}