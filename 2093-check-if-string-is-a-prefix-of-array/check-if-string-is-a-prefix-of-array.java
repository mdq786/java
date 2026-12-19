class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String temp = "";
        for(String word:words){
            temp +=word;
            // equals() comapre actual value.
            if(temp.equals(s)){ //(temp == s)copmare refernece nhi hoga
                return true;
            }
        }
        return false;
    }
}