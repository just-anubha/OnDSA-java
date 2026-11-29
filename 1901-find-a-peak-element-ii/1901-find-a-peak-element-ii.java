
class Solution {
    public int[] findPeakGrid(int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;

        int low = 0;
        int high = n-1;

        while(low <= high){

            int mid = low + (high-low)/2;

            int col = mid;
            int row = maxValue(mat, col, m);

            int left = (col > 0) ? mat[row][col-1] : -1;
            int right = (col < n-1) ? mat[row][col+1] : -1;

            if(mat[row][col] > left && mat[row][col] > right){

                return new int[]{row,col};
            }

            else if(mat[row][col] < right){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }

        return new int[]{-1,-1};
    }

    private int maxValue(int[][] mat, int col, int m){

        int maxValue = -1;
        int index = 0;

        for(int i = 0; i < m; i++){

            if(mat[i][col] > maxValue){
                maxValue = mat[i][col];
                index = i;
            }
        }

        return index;
    }
}
