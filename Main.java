

public class Main {

   public static int addNumbers(int a , int b) {
      return a + b;
  }

  public static String fullName(String a, String b) {
   return a + " " + b;
}


   public static void main(String[] args){
   //  Student student = new Student("Serwaa", 18, "Biology", 3.14,"ayirebiserwaa@gmail.com",123);

   //    System.out.println("Student Name: " + student.toString());

   // addNumbers(5, 10);
   // int result = addNumbers( 5, 10);
   // System.out.println("The sum of 5 and 10 is: " + result);

   // String myName = fullName("Abigail", "Ayirebi");
   // System.out.println("My full name is: " + myName);

   Car myCar = new Car();
   System.out.println("This is my car: " + myCar.model + " " + myCar.year);
   // System.out.println(myCar.model);
   // System.out.println(myCar.price);

      myCar.drive();
   }

   
      
      
}
