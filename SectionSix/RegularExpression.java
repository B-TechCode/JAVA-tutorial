public class RegularExpression {
    public static void main(String[] args) {
        String str1="a";
        System.out.println(str1.matches("[abc]"));
        System.out.println(str1.matches("[a-z0-9]"));

        //Meta Character
        System.out.println(str1.matches("\\w"));
        System.out.println(str1.matches("\\d"));  //for digit



        //Quantifier
        String str2="abcd";
        System.out.println(str2.matches("[a-z]*"));

        String str3="john@gmail.com";
        System.out.println(str3.matches(".*gmail.*"));


        //Find the email id is on gmail
        //Find the username and domain name from email

        String str4="programmer@gmail.com";
        System.out.println(str4.matches(".*gmail.*"));

        System.out.println();
        
    }
    
}
