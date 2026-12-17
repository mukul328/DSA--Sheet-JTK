package StringQuestions;

public class ReverseWordInString {


    static  String reverseWords(String s){
        String [] st = s.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();

        for(int i= st.length-1;i>=0;i--){
            sb.append(st[i]);

            if(i!=0){
                sb.append(" ");
            }
        }
        return  sb.toString();
    }

    public  static  void main(String[] args){

        String s = "My name is mukul Pandey";

        String ans = reverseWords(s);
        System.out.print(ans);

    }
}
