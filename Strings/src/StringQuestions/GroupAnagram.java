package StringQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagram {

   static List<List<String>> groupAnagram(String [] strgs){

        HashMap<String,List<String>> mp = new HashMap<>();

        for(String s: strgs){
            char [] ch = s.toCharArray();

            Arrays.sort(ch);

            String key = new String(ch);

            if(!mp.containsKey(key)){
                mp.put(key, new ArrayList<>());
            }

            mp.get(key).add(s);
        }
        return new ArrayList<>(mp.values());
    }

    public  static void main(String[] args){
        String[] strs = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>>sts = groupAnagram(strs);

        System.out.print(sts);
    }
}
