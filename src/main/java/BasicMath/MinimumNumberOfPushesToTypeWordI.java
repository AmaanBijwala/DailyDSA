package BasicMath;

import java.util.ArrayList;
import java.util.List;

public class MinimumNumberOfPushesToTypeWordI {

        public int minimumPushes(String word) {

            int pushes = 0;

            for (int i = 0; i < word.length(); i++) {

                pushes += (i / 8) + 1;
            }

            return pushes;
        }
    }