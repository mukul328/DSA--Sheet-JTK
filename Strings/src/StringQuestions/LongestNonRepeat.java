package StringQuestions;

import java.util.HashSet;
import java.util.Set;

public class LongestNonRepeat {

    static  int lengthOfLongestNonRepeat(String s){
        Set<Character> set = new HashSet<>();

        int left =0;

        int maxL =0;

        for(int right =0;right<s.length();right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));

            maxL = Math.max(maxL, right-left+1);
        }
        return maxL;
    }

    public static void main(String[] args){

        String ans = "abcabcca";

        int a = lengthOfLongestNonRepeat(ans);
        System.out.print(a);

    }
}
