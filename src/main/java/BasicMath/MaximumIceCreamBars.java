package BasicMath;

import java.util.Arrays;
    class MaximumIceCreamBars {
        public int maxIceCream(int[] costs, int coins) {
            Arrays.sort(costs);
            int res=0;
            for(int i:costs){
                if(coins-i<0)
                    break;
                coins=coins-i;
                res++;
            }
            return res;
        }
    }