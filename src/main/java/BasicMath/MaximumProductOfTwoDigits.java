package BasicMath;

public class MaximumProductOfTwoDigits {

        public int maxProduct(int n) {
            int f =0;
            int s =0;
            while(n>0){
                int d=n%10;
                System.out.println("digit "+d);
                if(d>f){
                    s=f;
                    f=d;
                }
                else if(d>s && s<f)
                    s=d;
                System.out.println("f "+f+"s "+s);
                n/=10;
            }
            return f*s;
        }
    }