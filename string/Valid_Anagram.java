class Solution {
    public boolean isAnagram(String s, String t) {
        int[] count=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            count[c- 'a']++;
        }
        for(int j=0;j<t.length();j++){
            char c=t.charAt(j);
            count[c- 'a']--;
        }
        for(int a=0;a<26;a++){
         if(count[a]!=0){
            return false;
         }      
      }
      return true;
    }
}