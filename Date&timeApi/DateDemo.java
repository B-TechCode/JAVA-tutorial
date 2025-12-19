
//This is for How many Years gone from 1970 to till yet.
// public class DateDemo {
//     public static void main(String[] args) {
//         System.out.println(System.currentTimeMillis()/1000/60/60/24/365);
        
//     }
    
// }

//This is for Date

// import java.util.*;
//  public class DateDemo{
//     public static void main(String[] args) {
//         Date d=new Date();
//         System.out.println(d);
//     }

// }

//This is for Calender

// import java.util.*;

// public class DateDemo{
//     public static void main(String[] args) {
//         GregorianCalendar gc=new GregorianCalendar();
//         System.out.println(gc.isLeapYear(2020));
//     }
// }

//JODA Time API

import java.util.*;

public class DateDemo{
    public static void main(String[] args) {
        Date d = new Date();
        d.setHours(21);
        System.out.println(d);
        
    }
}
