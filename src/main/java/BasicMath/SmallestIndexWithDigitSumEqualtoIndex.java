package BasicMath;

import java.util.Arrays;

public class SmallestIndexWithDigitSumEqualtoIndex {

        public int smallestIndex(int[] nums) {
            for(int i=0;i<nums.length;i++){
                if(getSum(nums[i])==i)
                    return i;
            }
            return -1;
        }
        public int getSum(int n){
            int sum=0;
            int d=0;
            while(n>0){  //n=542
                d=n%10; //2
                sum+=d; //0+2
                n/=10; //54
            }
            return sum;
        }


}
