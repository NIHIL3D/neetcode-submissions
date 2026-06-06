class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];
        Stack<List<Integer>> stack = new Stack<>();
        for(int i = 0; i < temperatures.length; i++){
            while(!stack.isEmpty() && stack.peek().get(0) < temperatures[i]){
                List<Integer> tmp = stack.pop();
                answer[tmp.get(1)] = i - tmp.get(1);
            }
            stack.push(List.of(temperatures[i], i));
        }
        return answer;
    }
}