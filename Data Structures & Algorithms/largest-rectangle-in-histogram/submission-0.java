class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans = heights[0];
        Stack<int[]> stack = new Stack<>();
        for(int i = 0; i<heights.length; i++){
            int[] pair = new int[2];
            pair[0] = i;
            pair[1] = heights[i];
            if(stack.isEmpty()){
                stack.push(pair);
                continue;
            }
            boolean poped = false;
            int[] latestPair = stack.peek();
            while (!stack.isEmpty() && pair[1] <= stack.peek()[1]) {
                latestPair = stack.pop();
                ans = Math.max(ans, (i - latestPair[0])*latestPair[1]);
                poped = true;
            }
            if(poped){
                    pair[0] = latestPair[0];
            }
            stack.push(pair);
        }
        while(!stack.isEmpty()){
            int[] pair = stack.pop();
            ans = Math.max(ans, (heights.length - pair[0])*pair[1]);
        }
        return ans;
    }
}