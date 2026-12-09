class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> ismin=new LinkedList<Integer>();
        List<Integer> ismax=new LinkedList<Integer>();
        List<Integer> ans=new LinkedList<Integer>();

        for(int i=0;i<matrix.length;i++){
            int min=matrix[i][0];
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]<min){
                    min=matrix[i][j];
                }

            }
            ismin.add(min);
        }

        for(int j=0;j<matrix[0].length;j++){
            int max=matrix[0][j];
            for(int i=0;i<matrix.length;i++){
                if(matrix[i][j]>max){
                    max=matrix[i][j];
                }

            }
            ismax.add(max);
        }

        for(int i=0;i<ismin.size();i++){
            if(ismax.contains(ismin.get(i))){
                ans.add(ismin.get(i));
            }
        }
        return ans;
    }
}