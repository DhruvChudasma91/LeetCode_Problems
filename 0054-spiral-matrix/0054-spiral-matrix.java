class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> result = new ArrayList<>();

        if(m == 0) {
            return result;
        }

        int rowBegin = 0;
        int rowEnd = m - 1;
        int colBegin = 0;
        int colEnd = n - 1;


        while(rowBegin <= rowEnd && colBegin <= colEnd) {

            //Traverse Right Side
            for(int i = colBegin; i <= colEnd; i++) {
                result.add(matrix[rowBegin][i]);
            }
            rowBegin++;

            //Traverse Down Side
            for(int j = rowBegin; j <= rowEnd; j++) {
                result.add(matrix[j][colEnd]);
            }
            colEnd--;

            if(rowBegin <= rowEnd) {
                //Traverse Left Side
                for(int i = colEnd; i >= colBegin; i--) {
                    result.add(matrix[rowEnd][i]);
                }
            }
            rowEnd--;

            if(colBegin <= colEnd) {
                //Traverse Up Side
                for(int j = rowEnd; j >= rowBegin; j--) {
                    result.add(matrix[j][colBegin]);
                }
            }
            colBegin++;
        }

        return result;
    }


    /**
        1, 2, 3, 4                 rb = 2     re = 1
        5, 6, 7, 8                 cb = 2     ce = 1
        9, 10, 11, 12
        13, 14, 15, 16


         1 2 3 4 8 12 16 15 14 13 9 5 6 7 11 10
    
    
    
     */
}