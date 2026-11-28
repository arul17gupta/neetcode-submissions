class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> map = new HashSet<>();
        int i = 0;
        int ans = 0;
        for(int j = 0 ;j<s.length();j++){
            char curr = s.charAt(j);
            while(map.contains(curr)){
                map.remove(s.charAt(i));
                i++;
            }
            map.add(curr);
            ans = Math.max(ans, j - i + 1);         
        }
        return ans;
    }
}
