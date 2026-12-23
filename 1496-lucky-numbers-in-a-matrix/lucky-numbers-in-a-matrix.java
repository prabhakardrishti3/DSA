class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        HashSet<Integer> rowmin=new HashSet<>();
        HashSet<Integer> colmax=new HashSet<>();
        for (int i=0;i<m;i++){
            int minValue=matrix[i][0];
            for (int j=0;j<n;j++){
                minValue=Math.min(minValue,matrix[i][j]);
            }
            rowmin.add(minValue);
        }
        
        for (int i=0;i<n;i++){
            int maxValue=matrix[0][i];
            for (int j=0;j<m;j++){
                maxValue=Math.max(maxValue,matrix[j][i]);
            }
            colmax.add(maxValue);
        }
        List<Integer> result = new ArrayList<>();
        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                if(rowmin.contains(matrix[i][j]) && colmax.contains(matrix[i][j])){
                    result.add(matrix[i][j]);
                }
            }
        }
       
        return result;
    }
}