class Solution {
    public int[] dailyTemperatures(int[] temperature) {
        int result[] = new int[temperature.length];
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < temperature.length; i++) {
            while (!stack.isEmpty() && stack.peek()[0] < temperature[i]) {
                int pair[] = stack.pop();
                result[pair[1]] = i - pair[1];
            }
            stack.push(new int[] {temperature[i], i});
        }
        return result;
    }
}
