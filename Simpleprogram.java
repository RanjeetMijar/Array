public class Simpleprogram {
    public static void main(String[] args) {
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        for (int num : numbers) {
            System.out.println(num);
        }
    }
}