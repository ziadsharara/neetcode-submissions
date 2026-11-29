class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


        HashMap<String, List<String>> groupedString = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String currentString = strs[i];
            char[] arrayOfCharForCurrentStringFromArray = currentString.toCharArray();
            Arrays.sort(arrayOfCharForCurrentStringFromArray);
            String sortedString = new String(arrayOfCharForCurrentStringFromArray);

            if (!groupedString.containsKey(sortedString)) groupedString.put(sortedString, new ArrayList<>());
            groupedString.get(sortedString).add(currentString);

        }

        return new ArrayList<>(groupedString.values());
    }
}
