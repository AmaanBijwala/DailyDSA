package BasicMath;
import java.util.*;
public class MaximumBuildingHeight {

        public int maxBuilding(int n, int[][] restrictions) {
            // Add sentinel: building 1 has height 0
            List<int[]> list = new ArrayList<>();
            list.add(new int[]{1, 0});
            for (int[] r : restrictions) list.add(r);
            list.add(new int[]{n, n - 1}); // n-1 is max possible for building n

            list.sort((a, b) -> a[0] - b[0]);
            int m = list.size();

            // Left pass: propagate constraints left to right
            for (int i = 1; i < m; i++) {
                int gap = list.get(i)[0] - list.get(i-1)[0];
                list.get(i)[1] = Math.min(list.get(i)[1], list.get(i-1)[1] + gap);
            }

            // Right pass: propagate constraints right to left
            for (int i = m - 2; i >= 0; i--) {
                int gap = list.get(i+1)[0] - list.get(i)[0];
                list.get(i)[1] = Math.min(list.get(i)[1], list.get(i+1)[1] + gap);
            }

            // Find max height achievable between each consecutive pair
            int ans = 0;
            for (int i = 1; i < m; i++) {
                int id1 = list.get(i-1)[0], h1 = list.get(i-1)[1];
                int id2 = list.get(i)[0],   h2 = list.get(i)[1];
                int gap = id2 - id1;
                // Peak between two points: climb from both sides
                int peak = (h1 + h2 + gap) / 2;
                ans = Math.max(ans, peak);
            }

            return ans;
        }
    }