class Solution {
     public boolean checkInclusion(String s1, String s2) {
            int start = 0;
            int end = 0;

            while (end < s2.length()) {
                if (s1.length() == (end-start)+1) {
                    if (substring(s1, s2.substring(start, end+1))) {
                        return true;
                    } else {
                        start++;
                    }
                } else {
                    end++;
                }
            }
            return false;
        }

        public boolean substring(String s1, String s2) {

            char[] chars = s1.toCharArray();
            Arrays.sort(chars);
            s1 = new String(chars);

            chars = s2.toCharArray();
            Arrays.sort(chars);
            s2 = new String(chars);

            return s1.equals(s2);
        }
        
}
