//This is ALL for the How to creating String Object


public class StringPractice1 {
    public static void main(String[] args) {
        String str1="Java Program";  //This is string pool Area

        String str2=new String("JAVA");//This string is created in Heap
        
        System.out.println(str2);
        System.out.println(str1);
    }
}

//String is Created by Char Array

// public class StringPractice1{
//     public static void main(String[] args) {
//         char c[]={'H', 'e','l','l','o'};
//         String str3=new String(c);
//         System.out.println(str3);       
//     }
// }

// Another way is Byte Array

// public class StringPractice1{
//     public static void main(String[] args) {
//         byte b[]={65,66,67,68};
//         String str4=new String(b);
//         System.out.println(str4);
        
//     }
// }


//String is Created by Char Array some indexing value
// public class StringPractice1{
//     public static void main(String[] args) {
//         char c[]={'H','e','l','l','o'};
//         String str3=new String(c,1,3);
//         System.out.println(str3);
//     }
// }

// Another way is Byte Array by some indexing value
// public class StringPractice1{
//         public static void main(String[] args) {
//             byte b[]={65,66,67,68};
//             String str4=new String(b,1,2);
//             System.out.println(str4);
//         }
// }

//Question is about All String Method

// public class StringPractice1{
//     public static void main(String[] args) {
//         String str1=new String("happy birthday");
//         System.out.println(str1.length());

//         //this is for upper case
//       String  str2=str1.toUpperCase();  
//       System.out.println(str2);

//       //For Lower Case
//       String str3=str1.toLowerCase();
//       System.out.println(str3);

//       //For Trim
      
//       String str4=new String("  Welcome   ");
//       System.out.println(str4);

//       str4=str4.trim();
//       System.out.println(str4);
        
//     }
// }


//How to replacing in java
// public class StringPractice1{
//     public static void main(String[] args) {
//         String str=new String("netbeans");
//         String str1=str.replace('e','M');
//         System.out.println(str1+ " "+str);
//     }
// }