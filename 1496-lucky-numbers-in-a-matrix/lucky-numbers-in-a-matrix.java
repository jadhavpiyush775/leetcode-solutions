class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> ans=new LinkedList<Integer>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(ismin(matrix,i,j) && ismax(matrix,i,j)){
                    ans.add(matrix[i][j]);
                    
                }
            }
        }
        return ans;

    }
    static boolean ismin(int [][]matrix,int r,int c){
        //checking in row
        int min=matrix[r][c];
        for(int i=0;i<matrix[r].length;i++){
            if(matrix[r][i]<min ){
                return false;
            }
                
            
        }
        return true;
    }

static boolean ismax(int [][]matrix,int r,int c){
    int max=matrix[r][c];
    for(int i=0;i<matrix.length;i++){
        if(matrix[i][c]>max){
            return false;
        }
    }
    return true;
}
    }
