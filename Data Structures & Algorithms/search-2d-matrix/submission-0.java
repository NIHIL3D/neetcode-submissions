class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0, r = matrix.length - 1, mid = 0;

        while(l<=r){
            mid = (r+l)/2;
            if(matrix[mid][0]>target)
                r = mid-1;
            else if (matrix[mid][matrix[mid].length - 1]<target)
                l = mid+1;
            else break;
            
        }

        int[] lastList = matrix[mid];
        l = 0; r = lastList.length - 1; 
        while(l<=r){
            mid = (r+l)/2;
            if(lastList[mid]>target)
                r = mid-1;
            else if (lastList[mid]<target)
                l = mid+1;
            else return true;
        }
        return false;
    }
}
