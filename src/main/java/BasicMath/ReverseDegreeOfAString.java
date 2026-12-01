package BasicMath;
public class ReverseDegreeOfAString {

    public int reverseDegree(String s) {
        int res=0;
        for(int i=0;i<s.length();i++){
            int n1='z'-s.charAt(i)+1;
            System.out.println(n1);
            res+=(n1*(i+1));
        }
        return res;
    }
}