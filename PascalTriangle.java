/*Problem Statement: Write a program to generate Pascal's triangle. 
In Pascal’s triangle, each number is the sum of the two numbers directly above it as shown in the figure below:
Input: N = 5, r = 5, c = 3 
Output: Element at position (r, c): 6
N-th row of Pascal’s triangle: 1 4 6 4 1
First n rows of Pascal’s triangle:
1 
1 1 
1 2 1 
1 3 3 1 
1 4 6 4 1  
Explanation: Pascal triangle for first 5 rows is shown above.
Input: N = 1, r = 1, c = 1
Output: Element at position (r, c): 1
N-th row of Pascal’s triangle: 1
First n rows of Pascal’s triangle:
1  
Explanation: N = 1 is the base case fof a pascal's triangle.
*/
import java.util.Scanner;

public class PascalTriangle {

    // Function to calculate nCr
    public static long nCr(int n, int r) {
        long res = 1;

        for (int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter N: ");
        int N = sc.nextInt();

        System.out.print("Enter row (r): ");
        int r = sc.nextInt();

        System.out.print("Enter column (c): ");
        int c = sc.nextInt();

        // Part 1: Element at (r, c)
        long element = nCr(r - 1, c - 1);
        System.out.println("\nElement at position (" + r + ", " + c + "): " + element);

        // Part 2: N-th Row
        System.out.print("\nN-th row of Pascal's Triangle: ");
        for (int i = 0; i < N; i++) {
            System.out.print(nCr(N - 1, i) + " ");
        }

        // Part 3: First N Rows
        System.out.println("\n\nFirst " + N + " rows of Pascal's Triangle:");

        for (int row = 0; row < N; row++) {
            for (int col = 0; col <= row; col++) {
                System.out.print(nCr(row, col) + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}