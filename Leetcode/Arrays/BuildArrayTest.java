
import java.util.Arrays;

public class BuildArrayTest {
    public static void main(String[] args) {

        BuildArraySolution solution = new BuildArraySolution();

        int[] nums = {0, 2, 1, 5, 3, 4};

        int[] result = solution.buildArray(nums);

        System.out.println(Arrays.toString(result));
    }
}

