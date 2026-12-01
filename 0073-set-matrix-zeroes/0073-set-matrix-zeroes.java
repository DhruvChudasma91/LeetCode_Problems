class Solution {
    public void setZeroes(int[][] matrix) {
        
        int n = matrix.length;
        int m = matrix[0].length;

        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(matrix[i][j] == 0) {
                    if(!rows.contains(i)) {
                        rows.add(i);
                    }

                    if(!cols.contains(j)) {
                        cols.add(j);
                    }
                }
            }
        }

        System.out.println(rows);
        System.out.println(cols);

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(rows.contains(i) || cols.contains(j)) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}