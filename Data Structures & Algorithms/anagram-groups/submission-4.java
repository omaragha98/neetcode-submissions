class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<String, List<String>> anagramToMatches = new HashMap<>(); 
        final List<List<String>> result = new ArrayList<>();       
        /// aabcccd
        /// bcccdaa
        /// [2,1,3,1,0,0,0,0,0.....]

        for (int i=0; i<strs.length; i++) {
            final String current = strs[i];

            final int[] count = new int[26];

            for (char c: current.toCharArray()) {
                count[c - 'a']++;
            }

            final String key = Arrays.toString(count);
            anagramToMatches.putIfAbsent(key, new ArrayList<>());
            anagramToMatches.get(key).add(current);
        }

        for (List<String> list: anagramToMatches.values()) {
            result.add(list);
        }

        return result;
    }
}
