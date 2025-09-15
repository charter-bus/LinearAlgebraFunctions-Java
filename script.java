import java.util.Scanner;
class LinAlgCalc {
    public static void main(String[] args) {
        System.out.println("Linear Algebra Calculator Initialized! :)");
        System.out.println("Available Calculations:");
        System.out.println("1)> Cross Product");
        System.out.println("2)> Vertices To Vectors");
        System.out.println("3)> Dot Product");
        System.out.println("4)> Inverse Matrix of Cofactors");
        System.out.println("5)> Determinant of a 3x3 Matrix");
        System.out.println("6)> Exit Program");
        //Report to the console that the program has begun
        //List the available Linear Algebra calculations that the program can perform
        Scanner scanner = new Scanner(System.in);
        while(true) {
            //Wait for user input to select a calculation
            //Based on user input, call the corresponding function
            //Display the result to the user
            //Loop back to wait for another user input

            System.out.println("Please select a calculation by entering the corresponding number:");
            int choice = scanner.nextInt();
            OUTER:
            switch (choice) {
                case 1:
                    // Call crossProduct function
                    System.out.println("You selected Cross Product.");
                    System.out.println("Please enter the components of the first vector (x y z) separated by spaces:");
                    double[] vectorA = new double[3];
                    for(int i = 0; i < 3; i++) {
                        vectorA[i] = scanner.nextDouble();
                    }
                    System.out.println("Please enter the components of the second vector (x y z) separated by spaces:");
                    double[] vectorB = new double[3];
                    for(int i = 0; i < 3; i++) {
                        vectorB[i] = scanner.nextDouble();
                    }
                    double[] resultVector = crossProduct(vectorA, vectorB);
                    System.out.println("The result crossProduct is: " + resultVector[0] + "i + " + resultVector[1] + "j + " + resultVector[2] + "k");
                    break;
                case 2:
                    System.out.println("You selected Vertices To Vectors.");
                    System.out.println("Please enter the amount of vertices (3 or 4):");
                    int vertCount = scanner.nextInt();
                    switch (vertCount) {
                        case 3:
                            {
                                System.out.println("Please enter the coordinates of vertex A (x y z) separated by spaces:");
                                double[] vertA = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertA[i] = scanner.nextDouble();
                                }       System.out.println("Please enter the coordinates of vertex B (x y z) separated by spaces:");
                                double[] vertB = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertB[i] = scanner.nextDouble();
                                }       System.out.println("Please enter the coordinates of vertex C (x y z) separated by spaces:");
                                double[] vertC = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertC[i] = scanner.nextDouble();
                                }       double[][] resultVectors = verticesToVectors(vertA, vertB, vertC, new double[]{0,0,0});
                                System.out.println("The resulting vectors are:");
                                System.out.println("Vector AB: " + resultVectors[0][0] + "i + " + resultVectors[0][1] + "j + " + resultVectors[0][2] + "k");
                                System.out.println("Vector AC: " + resultVectors[1][0] + "i + " + resultVectors[1][1] + "j + " + resultVectors[1][2] + "k");
                                break;
                            }
                        case 4:
                            {
                                System.out.println("Please enter the coordinates of vertex A (x y z) separated by spaces:");
                                double[] vertA = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertA[i] = scanner.nextDouble();
                                }       System.out.println("Please enter the coordinates of vertex B (x y z) separated by spaces:");
                                double[] vertB = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertB[i] = scanner.nextDouble();
                                }       System.out.println("Please enter the coordinates of vertex C (x y z) separated by spaces:");
                                double[] vertC = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertC[i] = scanner.nextDouble();
                                }       System.out.println("Please enter the coordinates of vertex D (x y z) separated by spaces:");
                                double[] vertD = new double[3];
                                for(int i = 0; i < 3; i++) {
                                    vertD[i] = scanner.nextDouble();
                                }       double[][] resultVectors = verticesToVectors(vertA, vertB, vertC, vertD);
                                System.out.println("The resulting vectors are:");
                                System.out.println("Vector AB: " + resultVectors[0][0] + "i + " + resultVectors[0][1] + "j + " + resultVectors[0][2] + "k");
                                System.out.println("Vector AC: " + resultVectors[1][0] + "i + " + resultVectors[1][1] + "j + " + resultVectors[1][2] + "k");
                                System.out.println("Vector AD: " + resultVectors[2][0] + "i + " + resultVectors[2][1] + "j + " + resultVectors[2][2] + "k");
                                break;
                            }
                        default:
                            System.out.println("Invalid number of vertices. Please enter either 3 or 4.");
                            break OUTER;
                    }
                    break;
                case 3:
                    // Call dotProduct function
                    System.out.println("You selected Dot Product.");
                    System.out.println("Please enter the components of the first vector (x y z) separated by spaces:");
                    double[] vectorC = new double[3];
                    for(int i = 0; i < 3; i++) {
                        vectorC[i] = scanner.nextDouble();
                    }
                    System.out.println("Please enter the components of the second vector (x y z) separated by spaces:");
                    double[] vectorD = new double[3];
                    for(int i = 0; i < 3; i++) {
                        vectorD[i] = scanner.nextDouble();
                    }
                    double resultDot = dotProduct(vectorC, vectorD);
                    System.out.println("The result dotProduct is: " + resultDot);
                    break;
                case 4:
                    // Call InverseMatrixCofactors function
                    System.out.println("You selected Inverse Matrix of Cofactors.");
                    System.out.println("Please enter the elements of the 3x3 matrix row by row, with elements separated by spaces:");
                    double[][] matrixA = new double[3][3];
                    for(int i = 0; i < 3; i++) {
                        for(int j = 0; j < 3; j++) {
                            matrixA[i][j] = scanner.nextDouble();
                        }
                    }
                    double[][] resultInverse = InverseMatrixCofactors(matrixA);
                    System.out.println("The adjugate (matrix of cofactors transposed) is:");
                    for(int i = 0; i < 3; i++) {
                        System.out.println(resultInverse[i][0] + " " + resultInverse[i][1] + " " + resultInverse[i][2]);
                    }
                    break;
                case 5:
                    // Call determinant3x3Matrix function
                    System.out.println("You selected Determinant of a 3x3 Matrix.");
                    System.out.println("Please enter the elements of the 3x3 matrix row by row, with elements separated by spaces:");
                    double[][] matrixB = new double[3][3];
                    for(int i = 0; i < 3; i++) {
                        for(int j = 0; j < 3; j++) {
                            matrixB[i][j] = scanner.nextDouble();
                        }
                    }
                    double resultDeterminant = determinant3x3Matrix(matrixB);
                    System.out.println("The determinant is: " + resultDeterminant);
                    break;
                case 6:
                    System.out.println("Exiting the program. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
        //Close the scanner upon exiting the loop (not reachable in this infinite loop)

    }
        /*
         * >Cross Product
         * Calculates the cross product of two 3D vectors.
         * INPUT: FLOAT || INT ARRAY, Two lists with 3 elements each.
         * OUTPUT: FLOAT ARRAY, A new vector that is perpendicular to both inputs.
         * 
         */
        public static double[] crossProduct(double[] vectorA, double[] vectorB) {
            double[] newVector = {0, 0, 0};
            newVector[0] = ((vectorA[1] * vectorB[2]) - (vectorA[2] * vectorB[1]));
            newVector[1] = ((vectorA[0] * vectorB[2]) - (vectorA[2] * vectorB[0])) * -1;
            newVector[2] = ((vectorA[0] * vectorB[1]) - (vectorA[1] * vectorB[0]));
            return newVector;
        }
        
        /*
         * >Vertices To Vectors
         * Given 3 or 4 points in 3D space, convert them into vectors based at vertA.
         * INPUT: 3 or 4 lists of 3 elements each.
         * OUTPUT: Array containing AB, AC, and AD vectors, ordered alphabetically.
         */
        public static double[][] verticesToVectors(double[] vertA, double[] vertB, double[] vertC, double[] vertD) {
            double[] vectorAB = {0, 0, 0};
            double[] vectorAC = {0, 0, 0};
            double[] vectorAD = {0, 0, 0};
            double[][] vectorArray = {vectorAB, vectorAC, vectorAD};
            for(int i = 0; i < 3; i++) {
                vectorAB[i] = vertB[i] - vertA[i];
                vectorAC[i] = vertC[i] - vertA[i];
                vectorAD[i] = vertD[i] - vertA[i];
            }
            return vectorArray;
        }
    
        /*
        * >Dot Product
        * Calculates the dot product between two 3D vectors.
        * INPUT: Two 3-element lists.
        * OUTPUT: Single scalar result.
        */
        public static double dotProduct(double[] vectorA, double[] vectorB) {
            double dotProductSum = 0;
            for(int i = 0; i < 3; i++) {
                dotProductSum += vectorA[i] * vectorB[i];
            }
            return dotProductSum; 
        }
        /*
        * >Inverse Matrix of Cofactors
        * Computes the adjugate (not final inverse) of a 3x3 matrix using cofactors.
        */
        public static double[][] InverseMatrixCofactors(double[][] matrixA) {
            double[][] cofactors = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};
            double[][] detMinors = {{0, 0, 0,}, {0, 0, 0}, {0, 0, 0}};
            double[][] transposedMatrix = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};
            detMinors[0][0] = ((matrixA[1][1] * matrixA[2][2]) - (matrixA[1][2] * matrixA[2][1]));
            detMinors[0][1] = ((matrixA[1][0] * matrixA[2][2]) - (matrixA[1][2] * matrixA[2][0]));
            detMinors[0][2] = ((matrixA[1][0] * matrixA[2][1]) - (matrixA[1][1] * matrixA[2][0]));
            detMinors[1][0] = ((matrixA[0][1] * matrixA[2][2]) - (matrixA[0][2] * matrixA[2][1]));
            detMinors[1][1] = ((matrixA[0][0] * matrixA[2][2]) - (matrixA[0][2] * matrixA[2][0]));
            detMinors[1][2] = ((matrixA[0][0] * matrixA[2][1]) - (matrixA[0][1] * matrixA[2][0]));
            detMinors[2][0] = ((matrixA[0][1] * matrixA[1][2]) - (matrixA[0][2] * matrixA[1][1]));
            detMinors[2][1] = ((matrixA[0][0] * matrixA[1][2]) - (matrixA[0][2] * matrixA[1][0]));
            detMinors[2][2] = ((matrixA[0][0] * matrixA[1][1]) - (matrixA[0][1] * matrixA[1][0]));

            cofactors[0][0] = detMinors[0][0];
            cofactors[0][1] = detMinors[0][1] * -1;
            cofactors[0][2] = detMinors[0][2];
            cofactors[1][0] = detMinors[1][0] * -1;
            cofactors[1][1] = detMinors[1][1];
            cofactors[1][2] = detMinors[1][2] * -1;
            cofactors[2][0] = detMinors[2][0];
            cofactors[2][1] = detMinors[2][1] * -1;
            cofactors[2][2] = detMinors[2][2];
    
            transposedMatrix[0][0] = cofactors[0][0];
            transposedMatrix[0][1] = cofactors[1][0];
            transposedMatrix[0][2] = cofactors[2][0];
            transposedMatrix[1][0] = cofactors[0][1];
            transposedMatrix[1][1] = cofactors[1][1];
            transposedMatrix[1][2] = cofactors[2][1];
            transposedMatrix[2][0] = cofactors[0][2];
            transposedMatrix[2][1] = cofactors[1][2];
            transposedMatrix[2][2] = cofactors[2][2];
    
            return transposedMatrix;
        }
    
        /*
        * >Determinant of a 3x3 Matrix
        * Calculates the determinant of a 3x3 matrix using cofactor expansion.
        * INPUT: 3x3 list of lists
        * OUTPUT: Single scalar determinant
        */
        public static double determinant3x3Matrix(double[][] matrixA) {
            double detA = 
            (matrixA[0][0] * ((matrixA[1][1] * matrixA[2][2]) - (matrixA[1][2] * matrixA[2][1]))) /
            - (matrixA[0][1] * ((matrixA[1][0] * matrixA[2][2]) - (matrixA[1][2] * matrixA[2][0]))) /
            + (matrixA[0][2] * ((matrixA[1][0] * matrixA[2][1]) - (matrixA[1][1] * matrixA[2][0])));
    
            return detA;
        }
}