package BasicMath;
import java.util.*;
public class DestroyingAsteroids {

        public boolean asteroidsDestroyed(int mass, int[] asteroids) {
            Arrays.sort(asteroids);
            long curMass=mass;
            for(int i:asteroids){
                if(curMass<i)
                    return false;
                curMass+=i;
            }
            return true;
        }
    }

