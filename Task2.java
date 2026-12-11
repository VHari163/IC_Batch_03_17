
import java.util.*;

public class Task2 {
    public static void main(String[] args) {

        // 9. Find All Triplets with Zero Sum
        int[] a1 = {-1, 0, 1, 2, -1, -4};

        Arrays.sort(a1);

        System.out.println("9. Zero Sum Triplets:");

        for (int i = 0; i < a1.length - 2; i++) {

            if (i > 0 && a1[i] == a1[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = a1.length - 1;

            while (left < right) {

                int sum = a1[i] + a1[left] + a1[right];

                if (sum == 0) {
                    System.out.println(
                        "[" + a1[i] + ", " + a1[left] + ", " + a1[right] + "]"
                    );

                    left++;
                    right--;

                    while (left < right && a1[left] == a1[left - 1]) {
                        left++;
                    }

                    while (left < right && a1[right] == a1[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }


        // 10. Find the Closest Pair to Target
        int[] a2 = {10, 22, 28, 29, 30, 40};
        int target = 54;

        Arrays.sort(a2);

        int left = 0;
        int right = a2.length - 1;

        int minDiff = Integer.MAX_VALUE;
        int first = 0, second = 0;

        while (left < right) {

            int sum = a2[left] + a2[right];
            int diff = Math.abs(target - sum);

            if (diff < minDiff) {
                minDiff = diff;
                first = a2[left];
                second = a2[right];
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("10. Closest Pair: " +
            first + " + " + second + " = " + (first + second));


        // 11. Maximum Sum of Non-Adjacent Elements
        int[] a3 = {3, 2, 7, 10};

        int prev2 = 0;
        int prev1 = 0;

        for (int num : a3) {

            int current = Math.max(prev1, prev2 + num);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("11. Maximum Non-Adjacent Sum: " + prev1);


        // 12. Minimum Number of Jumps
        int[] a4 = {2, 3, 1, 1, 4};

        int n = a4.length;
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        boolean reachable = true;

        for (int i = 0; i < n - 1; i++) {

            if (i > farthest) {
                reachable = false;
                break;
            }

            farthest = Math.max(farthest, i + a4[i]);

            if (i == currentEnd) {

                if (farthest == currentEnd) {
                    reachable = false;
                    break;
                }

                jumps++;
                currentEnd = farthest;

                if (currentEnd >= n - 1) {
                    break;
                }
            }
        }

        System.out.println("12. Minimum Jumps: " +
            (reachable ? jumps : -1));


        // 13. Find Duplicate and Missing Number
        int[] a5 = {1, 2, 2, 4, 5};

        int[] count = new int[a5.length + 1];

        int duplicate = -1;
        int missing = -1;

        for (int num : a5) {
            count[num]++;
        }

        for (int i = 1; i <= a5.length; i++) {

            if (count[i] == 2) {
                duplicate = i;
            }

            if (count[i] == 0) {
                missing = i;
            }
        }

        System.out.println("13. Duplicate: " + duplicate);
        System.out.println("    Missing: " + missing);


        // 14. Maximum Distance Between Same Elements
        int[] a6 = {1, 2, 3, 1, 4, 1};

        HashMap<Integer, Integer> firstIndex = new HashMap<>();

        int maxDistance = 0;

        for (int i = 0; i < a6.length; i++) {

            if (firstIndex.containsKey(a6[i])) {

                int distance = i - firstIndex.get(a6[i]);

                maxDistance = Math.max(maxDistance, distance);

            } else {
                firstIndex.put(a6[i], i);
            }
        }

        System.out.println("14. Maximum Distance: " + maxDistance);


        // 15. Check Whether Two Arrays Are Disjoint
        int[] a7 = {1, 3, 5, 7};
        int[] a8 = {2, 4, 6, 8};

        HashSet<Integer> set = new HashSet<>();

        for (int num : a7) {
            set.add(num);
        }

        boolean disjoint = true;

        for (int num : a8) {

            if (set.contains(num)) {
                disjoint = false;
                break;
            }
        }

        System.out.println("15. Arrays Disjoint: " + disjoint);


        // 16. Maximum Sum Circular Rotation
        int[] a9 = {8, 3, 1, 2};

        int totalSum = 0;
        int currentValue = 0;

        for (int i = 0; i < a9.length; i++) {
            totalSum += a9[i];
            currentValue += i * a9[i];
        }

        int maxValue = currentValue;

        for (int i = 1; i < a9.length; i++) {

            currentValue = currentValue + totalSum
                           - a9.length * a9[a9.length - i];

            maxValue = Math.max(maxValue, currentValue);
        }

        System.out.println("16. Maximum Circular Rotation Sum: " +
            maxValue);
    }
}
