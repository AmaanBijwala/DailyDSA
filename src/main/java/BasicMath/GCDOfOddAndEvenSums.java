package BasicMath;

import java.util.LinkedHashMap;
import java.util.Map;

public class GCDOfOddAndEvenSums {

    public int gcdOfOddEvenSums(int n) {
        int e=0;
        int o=0;
        for(int i=0;i<=2*n;i++){
            if(i%2==0)
                e+=i;
            else
                o+=i;
        }
        System.out.println("even :"+e);
        System.out.println("odd :"+o);
        int ans=1;
        for(int i=n;i>0;i--){
            System.out.println("i :"+i);
            if(e%i==0 && o%i==0){
                ans=i;
                break;}
        }
        return ans;
    }
}