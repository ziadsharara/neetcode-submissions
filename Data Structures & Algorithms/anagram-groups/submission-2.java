class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> groupedStrings = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            String currentString = strs[i];
            char[] charArray = currentString.toCharArray();
            Arrays.sort(charArray);
            String currentStringSorted = new String(charArray);

            if (!groupedStrings.containsKey(currentStringSorted)) groupedStrings.put(currentStringSorted, new ArrayList<>());
            groupedStrings.get(currentStringSorted).add(currentString); 
        }

        return new ArrayList<>(groupedStrings.values());
    }
}
