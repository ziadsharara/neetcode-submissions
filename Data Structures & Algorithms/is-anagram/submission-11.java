class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> listOfChar = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            listOfChar.put(s.charAt(i), listOfChar.getOrDefault(s.charAt(i), 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            if (t.length() < s.length()) return false;
            listOfChar.put(t.charAt(i), listOfChar.getOrDefault(t.charAt(i), 0) - 1);
            if (listOfChar.getOrDefault(t.charAt(i), -1) < 0) return false;
        }
        return true;
    }
}
