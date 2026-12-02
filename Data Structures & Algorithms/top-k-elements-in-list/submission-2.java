class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] res = new int[k];
        for (int i : nums) {
            if (!map.containsKey(i)) {
                map.put(i, 1);
            } else {
                int temp = map.get(i);
                map.put(i, temp + 1);
            }
        }

        List<int[]> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> element : map.entrySet()) {
            list.add(new int[] {element.getKey(), element.getValue()});
        }
        list.sort((a, b) -> b[1] - a[1]);
        for (int i = 0; i < k; i++) {
            res[i] = list.get(i)[0];
        }
        return res;
    }
}
