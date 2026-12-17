package StringQuestions;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicatesChar {


    static  String removeDuplicate(String string){
        char [] ch = string.toCharArray();

        Set<Character> set = new TreeSet<>();

        for(char c: ch){
            set.add(c);
        }



        StringBuilder ans = new StringBuilder();

        for(char c: set){
            ans.append(c);
        }

        return ans.toString();
    }

    public static void main(String []args){
        String ans  = "DDAABBCCBBDD";

        String a = removeDuplicate(ans);

        System.out.print(a);
    }
}
