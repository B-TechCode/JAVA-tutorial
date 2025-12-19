//By using string method, we can use startwith method

public class StringPractice2 {
    public static void main(String[] args) {
        String str1="Mr.Aakash.Chaurasiya";
       System.out.println(str1.startsWith("Mr"));

       //for endswith method
       System.out.println(str1.endsWith("Chaurasiya"));

       //if i want to find by indexing value then,
       System.out.println(str1.charAt(6));

       //if i want to find by last index then
       System.out.println(str1.lastIndexOf("."));

       //For Char
       System.out.println(str1.charAt(4));
    }    
}


//Finding the Difference between double equalto and toequals

// public class StringPractice2{
//     public static void main(String[] args) {
        // String str1="java";
        // String str2="java";
        // System.out.println(str1==str2);


        //OR
        // String str1="java";
        // String str2="java";
        // System.out.println(str1.equals(str2));

        //OR
        // String str1="JAVA";
        // String str2="java";
        // System.out.println(str1.equalsIgnoreCase(str2));


        //OR    
        // String str1="Pyramid";
        // String str2="Pyramid";
        // System.out.println(str1.compareTo(str2)); //if both are same, return 0.

        //if you want Combine two string then..
        // String str1="The Capital of Nepal";
        // String str2=" is Kathmandu";
        // System.out.println(str1.concat(str2));


//     }

// }