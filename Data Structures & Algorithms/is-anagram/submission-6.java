class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        char[] tSorted = t.toCharArray();
        char[] sSorted = s.toCharArray();

        Arrays.sort(tSorted);
        Arrays.sort(sSorted);

        return Arrays.equals(tSorted, sSorted);
    }
}
