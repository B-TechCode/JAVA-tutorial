public class StudentChallenge2 {
    public static void main(String[] args) {

        //Remove Special Character from a String
        String str="a!B@c#1$2%3";
        System.out.println(str.replaceAll("[^a-zA-Z0-9]", ""));   
    }   
}


//Remove Extra Space From String (here we can use (\\s+)  for removing the space)

// public class StudentChallenge2{
//     public static void main(String[] args) {
//         String str="abc  de  fgh  ijk  lmn  opq  rs  tuv  wx  yz";
//         System.out.println(str.replaceAll("\\s+", " "));
//     }
// }


//Find number of words in a string

// public class StudentChallenge2{
//     public static void main(String[] args) {
//         String str="abc  de  fgh  ijk  lmn  opq  rs  tuv  wx  yz";
//         str=str.replaceAll("\\s+", " ").trim();
//         String words[]=str.split("\\s");
//         System.out.println(words.length);
//     }
// }
