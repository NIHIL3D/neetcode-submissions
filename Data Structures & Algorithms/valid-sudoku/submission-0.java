class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> set = new HashSet<>();
        int r = 0, l = 0, c = 0;

        for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if(board[i][j] != '.'){
                        if(!set.contains(board[i][j])){
                            set.add(board[i][j]);
                        }
                        else
                            return false;
                    }
                }
                set = new HashSet<>();
        }
        for (int j = 0; j < 9; j++) {
                for (int i = 0; i < 9; i++) {
                    if(board[i][j] != '.'){
                        if(!set.contains(board[i][j])){
                            set.add(board[i][j]);
                        }
                        else
                            return false;
                    }
                }
                set = new HashSet<>();
        }
        while(c<9){
            for (int i = r; i < r+3; i++) {
                for (int j = l; j < l+3; j++) {
                    if(board[i][j] != '.'){
                        if(!set.contains(board[i][j])){
                            set.add(board[i][j]);
                            System.out.println(board[i][j]);
                        }
                        else
                            return false;
                    }
                }
            }
            set = new HashSet<>();
            c++;
            if(r <= 3){
                r+=3;
                continue;
            }
            l+=3;
            r = 0;
        }
        return true;
    }
}