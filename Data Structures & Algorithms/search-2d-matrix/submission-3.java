class Solution {

    public boolean searchInRow(int[][] matrix, int target, int row){
        int n = matrix[0].length;
        int st = 0, end = n-1;

        while(st <= end){
            int mid = st + (end-st)/2;
            if(matrix[row][mid] == target){
                return true;
            }else if(matrix[row][mid] > target){
                end = mid-1;
            }else{
                st = mid+1;
            }
        }
            return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int stRow = 0, endRow = m-1;
        // int stCol = 0; endCol = n-1;

        while(stRow <= endRow){
            int midRow = stRow + (endRow-stRow)/2;

            if(target >= matrix[midRow][0] && target <= matrix[midRow][n-1]){
                return searchInRow(matrix,target,midRow);

            }else if(target >= matrix[midRow][n-1]){
                stRow = midRow + 1;
            }else{
                endRow = midRow-1;
            }
        }
        return false;
    }
}
