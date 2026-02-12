package org.Task1;

import java.util.Arrays;

public class Question8 {
    public static void main() {

        int[][] list1 = {{1, 2}, {3, 4}};
        int[][] list2 = {{2, 5}, {-2, 1}};

        if (list1.length != list2.length || list1[0].length != list2[0].length) {
            System.out.println("Error: shold be of same dimensions.");
            return;
        }

        int rows = list1.length;
        int cols = list1[0].length;
        int[][] product = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                product[i][j] = list1[i][j] * list2[i][j];
            }
        }

        System.out.println("List 1:");
        printMatrix(list1);
        System.out.println("\nList 2:");
        printMatrix(list2);
        System.out.println("\nProduct (element-wise):");
        printMatrix(product);
    }

    // Helper method to print matrix
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}