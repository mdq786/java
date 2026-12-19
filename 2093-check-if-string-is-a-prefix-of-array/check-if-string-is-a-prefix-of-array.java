class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String temp = "";
        for(String word:words){
            temp +=word;
            if(temp.equals(s)){ //(temp == s) nhi hoga. in java.
                return true;
            }
        }
        return false;
    }
}