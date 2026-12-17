package StringBasic;



public class BuilinMethods {

    void main(){

        String s = "Mukul Pandey hello how are you";

        System.out.println(s.toUpperCase());

        System.out.println(s.indexOf('k'));//return the first Index of the character present in String
        System.out.println(s.indexOf("andey",5));
        System.out.println((s.contains("comeon")));
        


    }
}
