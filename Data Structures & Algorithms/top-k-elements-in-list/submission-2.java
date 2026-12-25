class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final Map<Integer, Integer> intToCount = new HashMap<>();
        final int[] result = new int[k];

        for (int i=0; i<nums.length; i++) {
            int value = nums[i];

            intToCount.putIfAbsent(value, 0);
            
            int currentCount = intToCount.get(value);
            intToCount.put(value, currentCount + 1);
        }

        // System.out.println(intToCount);

        // Sort map by value
        // Descending order
        Map<Integer, Integer> reverseSortedByValue = intToCount.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,
                LinkedHashMap::new
            ));

        // System.out.println(reverseSortedByValue);

        final var descendingKeys = new ArrayList<>(reverseSortedByValue.keySet());
        for (int i=0; i<k; i++) {
            result[i] = descendingKeys.get(i);
        }

        // System.out.println(result);

        return result;
    }
}
