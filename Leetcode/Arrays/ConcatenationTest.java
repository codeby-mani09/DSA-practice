import java.util.Arrays;

public class ConcatenationTest {
    public static void main(String[] args) {

        ConcatenationSolution solution = new ConcatenationSolution();

        int[] nums = {1, 2, 1};

        int[] result = solution.getConcatenation(nums);

        System.out.println(Arrays.toString(result));
    }
}
