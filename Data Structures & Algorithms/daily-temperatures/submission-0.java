class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int x = temperatures.length;
        int[] result = new int[x];
        for (int i = 0; i < x; i++) {
            int count = 1;
            int j = i + 1;
            while (j < x) {
                if (temperatures[j] > temperatures[i]) {
                    break;
                }
                j++;
                count++;
            }
            if (j == x) {
                result[i] = 0;
            } else {
                result[i] = count;
            }

        }
        return result;
    }
}