package BasicMath;
import java.util.*;
public class RankTransformOfAnArray {

        public int[] arrayRankTransform(int[] arr) {
            int[] a=new int[arr.length];
            for(int i=0;i<arr.length;i++){
                a[i]=arr[i];
            }
            Arrays.sort(a);
            Map<Integer,Integer>m=new HashMap<>();
            int c=1;
            for(int i:a){
                if(m.containsKey(i)){
                    //;
                }
                else{
                    m.put(i,c++);
                }
            }
            for(int i=0;i<arr.length;i++){
                arr[i]=m.get(arr[i]);
            }

            return arr;
        }
    }