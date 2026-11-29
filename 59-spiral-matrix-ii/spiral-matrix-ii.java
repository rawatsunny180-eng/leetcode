class Solution {
    public int[][] generateMatrix(int n) {
        int count=1;
        int col=0,maxcol=n-1;
        int row=0,maxrow=n-1;
        int[][] array=new int[n][n];
        while(row<=maxrow && col<=maxcol){
            //top
            for(int i=col;i<=maxcol;i++){
                array[row][i]=count;
                count++;
            }
            row++;
            //right
            for(int i=row;i<=maxrow;i++){
                array[i][maxcol]=count;
                count++;
            }
            maxcol--;
            //bottom
            for(int i=maxcol;i>=col;i--){
                array[maxrow][i]=count;
                count++;
            }
            maxrow--;
            //left
            for(int i=maxrow;i>=row;i--){
                array[i][col]=count;
                count++;
            }
            col++;
            
        }
        return array;
    }
}