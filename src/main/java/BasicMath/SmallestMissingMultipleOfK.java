package BasicMath;

import java.util.*;
import java.util.List;

public class SmallestMissingMultipleOfK {


        public int missingMultiple(int[] nums, int k) {
            Set<Integer> seen = new HashSet<>();
            for (int num : nums) {
                seen.add(num);
            }
            int ans = k;
            while (seen.contains(ans)) {
                ans += k;
            }
            return ans;
        }
    }