import java.util.Arrays;

public class RunningSumTest {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums = {1, 2, 3, 4};

        int[] result = solution.runningSum(nums);

        System.out.println(Arrays.toString(result));
    }
}
    

