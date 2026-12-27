class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<String, List<String>> sortedToString = new HashMap<>();
        final List<List<String>> result = new ArrayList<>();

        for (int i=0; i<strs.length; i++) {
            String str = strs[i];
            final char[] strCharArr = str.toCharArray();
            Arrays.sort(strCharArr);

            final String sortedString = new String(strCharArr);

            sortedToString.putIfAbsent(sortedString, new ArrayList<>());
            sortedToString.get(sortedString).add(str);
        }
        

        for (List<String> list : sortedToString.values()) {
            result.add(list);
        }

        return result;
    }
}
