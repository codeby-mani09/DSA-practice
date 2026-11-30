public class SecondLargestTest {
    public static void main(String[] args) {

        SecondLargestSolution solution = new SecondLargestSolution();

        int[] arr = {12, 35, 1, 10, 34, 1};

        int result = solution.getSecondLargest(arr);

        System.out.println("Second largest element: " + result);
    }
}