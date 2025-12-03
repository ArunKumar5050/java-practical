public class threeDimensional {
    public static void main(String[] args) {
        // Creating a 3D array
        int[][][] threeDArray = {
            {
                {1, 2, 3},
                {4, 5, 6}
            },
            {
                {7, 8, 9},
                {10, 11, 12}
            }
        };

        // Accessing and printing elements of the 3D array
        for (int i = 0; i < threeDArray.length; i++) {
            for (int j = 0; j < threeDArray[i].length; j++) {
                for (int k = 0; k < threeDArray[i][j].length; k++) {
                    System.out.println("Element at [" + i + "][" + j + "][" + k + "]: " + threeDArray[i][j][k]);
                }
            }
        }
    }
}