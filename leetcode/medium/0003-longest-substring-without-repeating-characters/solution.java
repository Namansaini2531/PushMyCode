class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();

        int l = 0;
        int maxlen = 0;

        for(int r = 0; r < s.length(); r++){

            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }

            set.add(s.charAt(r));

            int len = r - l + 1;

            maxlen = Math.max(len, maxlen);
        }
        return maxlen;
    }
}