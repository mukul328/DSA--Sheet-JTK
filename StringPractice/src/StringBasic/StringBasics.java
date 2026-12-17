//package StringBasic;



static int countVowel(String s){

    int ans =0;

    for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='a'|| s.charAt(i)=='e'||s.charAt(i)=='i'|| s.charAt(i)=='o'
        || s.charAt(i)=='u' ||s.charAt(i)=='A'|| s.charAt(i)=='E'||s.charAt(i)=='I'|| s.charAt(i)=='O'
                || s.charAt(i)=='U'){
            ans++;
        }
    }


    return ans;
}



public class StringBasics {


}

void main() {

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the String ");
    String s =sc.nextLine();

    int ans = countVowel(s);

    System.out.println(ans);
}
