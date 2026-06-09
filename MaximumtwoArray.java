//Find a maximaum number in a 2D array
import java.util.Scanner;
public class MaximumtwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns:");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] array = new int[rows][cols];
        
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = sc.nextInt();
            }
        }
        
        // Find the maximum number in the 2D array
        int max = Integer.MIN_VALUE; // Initialize max with the smallest possible integer
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                    max = Math.max(max, array[i][j]); // Update max if a larger number is found
                }
            }
        System.out.println("The maximum number in the array is: " + max);
    }
    }
