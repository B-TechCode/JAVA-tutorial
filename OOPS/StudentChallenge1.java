

//properties and Constructor(product)

class Product{
    private String itemNo;
    private String name;
    private double price;
    private short  qty;

//Default constructor
    public Product(){
        itemNo="A25";
        name="Akash";
        price=5.5;
        qty=5;
    }


    //Parameterized constructor
    public Product(String i, String n, double p, short q){
        itemNo = i;
        name=n;
        price=p;
        qty=q;

    }
//Getter for itemNo
    public String  getItemNo(){
        return itemNo;

    }

    //Geeter for Nmae
    public String getName(){
        return name;
    }

    //Getter for price
    public double getPrice(){
        return price;

    }

    public short getQty(){
        return qty;
    }

    //Setter for itemNo

    public void setItemNo(String itemNo){
        this.itemNo=itemNo;
    }

    //Setter for name
    public void setName(String name){
        this.name=name;
    }

    //setter for price

    public void setPrice(double price){
        this.price=price;
    }

    // Setter for quantity
    public void setQty(short qty) {
        this.qty = qty;
    }


    //Display method to print product details
    public void displayProduct(){
        System.out.println("Item No: " + itemNo);
        System.out.println("Nmae: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + qty);
    }
}



public class StudentChallenge1 {
    public static void main(String[] args) {
        Product p1=new Product();

        //Creating an object using the default Constructor
        System.out.println("Default product Details:");
        p1.displayProduct();

        //Creating an object using parameter constr
        Product p2=new Product("B10", "Laptop" , 1500.75,(short) 10);
        System.out.println("\nParameterized product Details:");
        p2.displayProduct();
        
    }
    
}


//The above given question is same here also But
//Here the question is How to create object by using Array
//This is For Subject constructor


// class Subject {
//     private String subID;
//     private String name;
//     private int maxMarks;
//     private int marksObtain;

//     // Constructor
//     public Subject(String subID, String name, int maxMarks) {
//         this.subID = subID;
//         this.name = name;
//         this.maxMarks = maxMarks;
//     }

//     // Getter methods
//     public String getSubID() { return subID; }
//     public String getName() { return name; }
//     public int getMaxMarks() { return maxMarks; }
//     public int getMarksObtain() { return marksObtain; }

//     // Setter methods
//     public void setMaxMarks(int mm) {
//         maxMarks = mm;
//     }

//     public void setMarksObtain(int m) {
//         marksObtain = m;
//     }

//     boolean isQualified(){
//         return marksObtain>=maxMarks/10*4;
//     }

//     public String toString(){
//         return "\nSubject ID:"+subID+"\nName :"+name+"\nMarks obtained: "+marksObtain;
//     }
// }



// public class StudentChallenge1{
//     public static void main(String[] args) {
//         Subject subs[]=new Subject[3];
//         subs[0]=new Subject("s101", "DS", 100);
//         subs[1]=new Subject("s102", "Algorithm", 100);
//         subs[2]=new Subject("s103", "Operating System", 100);

//         for(Subject s:subs){
//             System.out.println(s);
//         }


        
//     }
// }