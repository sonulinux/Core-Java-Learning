// 2D is known as array of array

public class twoDArray {

    public static void main(String[] args) {

        // syntax of 2D array
        //int[][] <variable name> = new int[<size of array>][size of array]
        //int[][] mat = new int[2][2] // it means array is 2*2

//        int[][] mat = new int[][]{
//                {1, 2, 3},
//        {
//            4, 5, 6
//        }
//    };

        // Question traverse the 2D array

//        for (int i = 0; i < mat.length; i++) {
//            for (int j = 0; j < mat[0].length; j++) {
//                System.out.print(mat[i][j]);
//            }
//            System.out.println();
//
//        }


        // Question if i want to get 6 value from the matrix

//        System.out.println(mat[1][2]);

        // Question if the matix column and row are different

        // Taking char type matrix

//        char[][] mat = new char[3][2]; // 3 rows and 2 columns
//        mat[0][0] = 'a';
//        mat[0][1] = 'b';
//        mat[1][0] = 'c';
//        mat[1][1] = 'd';
//        mat[2][0] = 'e';
//        mat[2][1] = 'f';
//        for (int i = 0; i < mat.length; i++) {
//            for (int j = 0; j < mat[i].length; j++) { // in columns loop run length times of row
//                System.out.print(mat[i][j]);
//
//            }
//            System.out.println();
//        }

        // jagged array :- array of array is different length

//        example of jagged array

        char[][] mat = new char[3][];
        mat[0] = new char[2];
        mat[1] = new char[3];
        mat[2] = new char[2];
        mat[0][0] = 'a';
        mat[0][1] = 'b';
        mat[1][0] = 'c';
        mat[1][1] = 'd';
        mat[1][2] = 'e';
        mat[2][0] = 'f';
        mat[2][1] = 'g';

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j]);
            }
            System.out.println();
        }




    }
}