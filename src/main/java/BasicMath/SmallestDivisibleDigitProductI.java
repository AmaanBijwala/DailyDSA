package BasicMath;

import java.util.Arrays;
import java.util.List;

public class SmallestDivisibleDigitProductI {

        public int smallestNumber(int n, int t) {
            while (true) {
                int product = 1;
                int x = n;

                while (x > 0) {
                    product *= (x % 10);
                    x /= 10;
                }

                if (product % t == 0)
                    return n;

                n++;
            }
        }
    }