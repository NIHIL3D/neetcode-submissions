class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        res = []
        board = [['.']*n for i in range(n)]

        cols = set()
        posDiag = set()
        negDiag = set()

        def backtrack(r):
            if r == n:
                copy = ["".join(row) for row in board]
                res.append(copy)
                return

            for c in range(n):
                if c in cols or (c + r) in posDiag or (c-r) in negDiag:
                    continue
                
                cols.add(c)
                posDiag.add(c+r)
                negDiag.add(c-r)
                board[r][c] = 'Q'

                backtrack(r+1)

                cols.remove(c)
                posDiag.remove(c+r)
                negDiag.remove(c-r)
                board[r][c] = '.'

            return
        
        backtrack(0)
        return res