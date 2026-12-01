package BasicMath;

public class ConcatenateNonZeroDigitsAndMultiplyBySumI {
        public long sumAndMultiply(int n) {
            long sum=0;
            StringBuilder s=new StringBuilder();
            while(n>0){
                int d=n%10;
                if(d==0){
                    n/=10;
                    continue;
                }
                sum+=d;
                s.append(d);
                n/=10;
            }
            String st=s.reverse().toString();
            if(st.isEmpty()) return 0;
            return sum * Long.parseLong(st) ;
        }
    }