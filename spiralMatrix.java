

public class spiralMatrix {
    public static void printSpiral(int matrix[][]){
        int startCol=0;
        int startRow=0;
        int EndCol=matrix[0].length-1;
        int EndRow=matrix.length-1;
        while(startCol<=EndCol && startRow<=EndRow){
            //top
            for(int j=startCol;j<=EndCol;j++){
                System.out.print(matrix[startRow][j]+" ");
            }
            //right
            for(int i=startRow+1;i<=EndRow;i++){
                System.out.print(matrix[i][EndCol]+" ");
            }
            //bottom
            for(int j=EndCol-1;j>=startCol;j--){
                if(startCol == EndCol){
                    break;
                }
                System.out.print(matrix[EndRow][j]+" ");
            }
            //left
            for(int i=EndRow-1;i>=startRow+1;i--){
                if(startRow == EndRow){
                    break;
                }
                System.out.print(matrix[i][startCol]+" ");
            }
            startCol++;
            startRow++;
            EndCol--;
            EndRow--;
        }
    }
    public static void main(String[] args) {
        int matrix[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
            printSpiral(matrix);
            }
        
    
    }

