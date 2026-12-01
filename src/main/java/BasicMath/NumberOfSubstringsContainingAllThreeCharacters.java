package BasicMath;
/*
* You are given an integer n. You need to check whether it is an armstrong number or not. Return true if it is an armstrong number, otherwise return false.
An armstrong number is a number which is equal to the sum of the digits of the number, raised to the power of the number of digits.
* */
public class NumberOfSubstringsContainingAllThreeCharacters {

        public int numberOfSubstrings(String s) {
            int a=-1;
            int b=-1;
            int c=-1;
            int total=0;
            int min=Integer.MAX_VALUE;
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(ch=='a'){
                    a=i;
                }else if(ch=='b'){
                    b=i;
                }else{
                    c=i;
                }

                min=Math.min(a,Math.min(b,c));

                if(a>-1 && b>-1 && c>-1){
                    total+=(1+min);
                }
            }

            return total;
        }
    }