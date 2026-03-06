import java.util.*;

public class TwoSumDetector {

    public void findTwoSum(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            int complement = target - num;

            if (map.containsKey(complement)) {
                System.out.println("Pair: " + num + " + " + complement);
                return;
            }

            map.put(num, 1);
        }

        System.out.println("No pair found");
    }

    public static void main(String[] args) {

        int[] arr = {500, 300, 200};

        TwoSumDetector detector = new TwoSumDetector();

        detector.findTwoSum(arr, 500);
    }
}