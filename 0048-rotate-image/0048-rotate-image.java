class Solution {
    public void rotate(int[][] matrix) {
        
        reverse(matrix);
        transpose(matrix);

    }

    public void reverse(int[][] matrix) {

        int s = 0;
        int e = matrix.length - 1;

        while(s < e) {

            int[] temp = matrix[s];
            matrix[s] = matrix[e];
            matrix[e] = temp;
            s++;
            e--;
        }
    }

    public void transpose(int[][] matrix) {

        for(int i = 0; i < matrix.length; i++) {
            for(int j = i; j < matrix.length; j++) {

                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
                
            }
        }
    }
}