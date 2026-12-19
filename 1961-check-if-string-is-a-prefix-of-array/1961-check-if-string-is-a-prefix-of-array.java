class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;

        for (int i = 0; i < words.length; i++) {
            int len = words[i].length();

            if (j == s.length()) return true;

            if (j + len > s.length()) return false;

            if (!words[i].equals(s.substring(j, j + len))) {
                return false;
            } else {
                j += len;
            }
        }

        return j == s.length();
    }
}