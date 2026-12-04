class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0, j = s.length() - 1;
        if (s.length() == 1)
            return 0;
        while (i <= j) {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if (ch1 == ch2)
                return i;
            i++;
            j--;
        }
        return -1;
    }
}