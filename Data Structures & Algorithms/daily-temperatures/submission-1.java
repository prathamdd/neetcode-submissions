class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack < int[] > temps = new Stack <>();
        for (int i =0; i < temperatures.length; i++){
            while (!temps.isEmpty() && temperatures[i] > temps.peek()[0]){
                int[] pair = temps.pop();
                result[pair[1]] = i - pair[1];
            }
            temps.push(new int[] {temperatures[i], i});
        }
        return result;
    }
}
