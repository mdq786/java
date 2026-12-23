class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[]arr = new int[26];
        Arrays.fill(arr, -1);
        long result = 0;
        for(int i=0;i<n;i++){
            int ch = s.charAt(i) - 'a';
            int leftstart = i - arr[ch];
            int rightend = n - i;
            result += (long)leftstart * rightend;
            arr[ch] = i;
        }
        return result;
    }
}