import java.util.Scanner;

public class twodarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        System.out.println("Enter row and column");
        row = sc.nextInt();
        col = sc.nextInt();
        int[][] A = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.println("Enter value at:A["+i+"]["+j+"]");

                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Elements in the array:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }
    }
}