class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] pair = new int[position.length][2];
        for (int i = 0; i < position.length; i++) {
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }
        Arrays.sort(pair, (a,b)-> Integer.compare(b[0], a[0]));
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for (int i = 0; i < pair.length; i++) {
            int tmp = stack.peek();
            double t1 = (double) (target - pair[tmp][0])/pair[tmp][1];
            double t2 = (double) (target - pair[i][0])/pair[i][1];
            if(t1 < t2){
                stack.push(i);
            }
        }
        return stack.size();
    }
}