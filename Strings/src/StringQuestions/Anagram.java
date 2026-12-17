package StringQuestions;



public class Anagram {


    static boolean anagram(String s, String t){

        int arr[] = new int[256];
        if(s.length()!= t.length()) return  false;

        for(int i=0;i<s.length();i++){
                arr[s.charAt(i)]++;
        }

        for(int i=0;i<t.length();i++){
            arr[t.charAt(i)]--;
        }

        for(int i=0;i< arr.length;i++){
            if(arr[i]!=0){
                return false;
            }
        }
    return  true;
    }


    public  static  void main(String[] args){
        String s = "ate";
        String t = "tat";

       boolean response = anagram(s,t);
       System.out.print(response);
    }
}
