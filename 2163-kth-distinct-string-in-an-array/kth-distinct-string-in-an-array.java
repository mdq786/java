class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String str:arr){
            if(map.containsKey(str)){
                int freq = map.get(str);
                map.put(str,freq+1);
            }
            else map.put(str,1);
        }
        for(String strr:arr){
            if(map.get(strr) == 1){
                k--;
            }
            if(k == 0) return strr;
        }
        return "";
    }
}