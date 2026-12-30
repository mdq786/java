
class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashSet<String> set = new HashSet<>();
        HashSet<String> duplicate = new HashSet<>();
        for (String str : arr) {
            if (set.contains(str)) {
                duplicate.add(str);
            } else {
                set.add(str);
            }
        }
        for (String str : arr) {
            if (!duplicate.contains(str)) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        return "";
    }
}
