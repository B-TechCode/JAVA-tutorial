

/** @author Aakash Prasad
 * @version 2.0
 * @since 2015
 **/

 /** 
  * 
  *@author Aakash Prasad
  *Class for Library Book
  */

public class Book {

    /** 
     *@value 10 defaault value
     */
    static int val=10;

    /**
     * parameterized constructor
     * @param s Book Name
     */

    public Book(String s){
       
    }

     /**
         *Issue a Book to a Student 
         * @param roll number of a Student
         * @throw Exception  if book is not available, throws Exception
         */


    public void issue(int roll) throws Exception{

    }

     /** 
        * Check if book is available
        *@param str Book Name
        *@return if book is available return true else false
        */


    public boolean available(String str){
        return true;
    }
    /** 
     * Get Book name
     * @param id Book id
     * @return return Book name
    */

    public String getName(int id){
        return "";
    }
}
