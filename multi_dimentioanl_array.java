//2D arrays
public class MultiDimensionalArrayDemo {
    public static void main(String[] args) {

        // Declare and initialize a 2D array (3 rows x 3 columns)
        int[][] matrix = {
            {1, 2, 3},    // row 0
            {4, 5, 6},    // row 1
            {7, 8, 9}     // row 2
        };

        // Accessing individual elements
        System.out.println("Element at row 1, column 2: " + matrix[1][2]); // Outputs 6

        // Loop through the 2D array and print all elements
        System.out.println("Full 2D Matrix:");
        for (int i = 0; i < matrix.length; i++) {            // Loop through rows
            for (int j = 0; j < matrix[i].length; j++) {     // Loop through columns
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // Move to next row
        }
    }
}

//3D arrays
/*

*/