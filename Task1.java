
import java.util.*;

public class Task1{
    public static void main(String[] args) {

        // 1. Replace Each Element with Its Rank
        int[] a1 = {40, 10, 20, 30};

        int[] temp = a1.clone();
        Arrays.sort(temp);

        HashMap<Integer, Integer> rank = new HashMap<>();
        int r = 1;

        for (int x : temp) {
            if (!rank.containsKey(x)) {
                rank.put(x, r++);
            }
        }

        for (int i = 0; i < a1.length; i++) {
            a1[i] = rank.get(a1[i]);
        }

        System.out.println("1. Rank: " + Arrays.toString(a1));


        // 2. Find Smallest Missing Positive Number
        int[] a2 = {3, 4, -1, 1};

        int i = 0;

        while (i < a2.length) {
            int correct = a2[i] - 1;

            if (a2[i] > 0 && a2[i] <= a2.length &&
                a2[i] != a2[correct]) {

                int t = a2[i];
                a2[i] = a2[correct];
                a2[correct] = t;

            } else {
                i++;
            }
        }

        int missing = a2.length + 1;

        for (i = 0; i < a2.length; i++) {
            if (a2[i] != i + 1) {
                missing = i + 1;
                break;
            }
        }

        System.out.println("2. Smallest Missing Positive: " + missing);


        // 3. Rearrange Array in Wave Form
        int[] a3 = {1, 2, 3, 4, 5};

        for (i = 0; i < a3.length - 1; i += 2) {
            int t = a3[i];
            a3[i] = a3[i + 1];
            a3[i + 1] = t;
        }

        System.out.println("3. Wave Form: " + Arrays.toString(a3));


        // 4. Maximum Element in Every Window
        int[] a4 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        Deque<Integer> dq = new ArrayDeque<>();

        System.out.print("4. Window Maximum: ");

        for (i = 0; i < a4.length; i++) {

            // Remove indices outside the window
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements
            while (!dq.isEmpty() &&
                   a4[dq.peekLast()] <= a4[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                System.out.print(a4[dq.peekFirst()] + " ");
            }
        }

        System.out.println();


        // 5. Minimum Distance Between Two Elements
        int[] a5 = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int x = 5, y = 6;
        int lastX = -1, lastY = -1;
        int minDist = Integer.MAX_VALUE;

        for (i = 0; i < a5.length; i++) {

            if (a5[i] == x) {
                lastX = i;

                if (lastY != -1) {
                    minDist = Math.min(minDist, lastX - lastY);
                }
            }

            if (a5[i] == y) {
                lastY = i;

                if (lastX != -1) {
                    minDist = Math.min(minDist, lastY - lastX);
                }
            }
        }

        if (x == y) {
            minDist = 0;
        }

        System.out.println("5. Minimum Distance: " +
            (minDist == Integer.MAX_VALUE ? -1 : minDist));


        // 6. Maximum Circular Subarray Sum
        int[] a6 = {5, -3, 5};

        int total = 0;
        int maxSum = a6[0];
        int minSum = a6[0];

        int currentMax = 0;
        int currentMin = 0;

        for (int num : a6) {

            currentMax = Math.max(num, currentMax + num);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(num, currentMin + num);
            minSum = Math.min(minSum, currentMin);

            total += num;
        }

        int circularSum = total - minSum;

        int answer = (maxSum < 0) ?
                     maxSum :
                     Math.max(maxSum, circularSum);

        System.out.println("6. Circular Maximum Sum: " + answer);


        // 7. Maximum-Minimum Order
        int[] a7 = {1, 2, 3, 4, 5, 6};

        int[] result = new int[a7.length];

        int left = 0;
        int right = a7.length - 1;

        for (i = 0; i < a7.length; i++) {

            if (i % 2 == 0) {
                result[i] = a7[right--];
            } else {
                result[i] = a7[left++];
            }
        }

        System.out.println("7. Maximum-Minimum: " +
            Arrays.toString(result));


        // 8. Maximum Occurring Element
        int[] a8 = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : a8) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        int maxElement = Integer.MAX_VALUE;

        for (int num : frequency.keySet()) {

            int count = frequency.get(num);

            if (count > maxFreq ||
               (count == maxFreq && num < maxElement)) {

                maxFreq = count;
                maxElement = num;
            }
        }

        System.out.println("8. Maximum Occurring Element: " +
            maxElement);
    }
}
