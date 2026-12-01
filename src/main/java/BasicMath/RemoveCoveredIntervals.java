package BasicMath;
import java.util.*;
public class RemoveCoveredIntervals {
        public int removeCoveredIntervals(int[][] intervals) {
            Arrays.sort(intervals, (a, b) ->
                    a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]
            );

            int count = 0;
            int maxEnd = 0;

            for (int[] interval : intervals) {
                if (interval[1] > maxEnd) {
                    count++;
                    maxEnd = interval[1];
                }
            }

            return count;
        }
    }