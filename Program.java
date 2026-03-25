import java.util.Scanner;
public class Program {
    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        int n;
        System.out.println("Enter numper of elements");
        n = s1.nextInt();
        int [] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter elements" + ( i + 1));
            numbers[i] = s1.nextInt();
        }
        System.out.println("displaying array elements");
        for (int num : numbers) {
            System.out.print(num +"\t");
        }
        }
    }
