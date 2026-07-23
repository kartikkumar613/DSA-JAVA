public class diagonalSum {
    public static int diagonalsum(int matrix[][]){
        int sum = 0;

        for(int i = 0; i < matrix.length; i++){
            // primary diagonal
            sum += matrix[i][i];

            // secondary diagonal
            if(i != matrix.length - 1 - i){
                sum += matrix[i][matrix.length - 1 - i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int matrix[][] = {
            {1,2,3},
            {5,6,7},
            {9,10,11}
            };

        System.out.println(diagonalsum(matrix));
    }
}