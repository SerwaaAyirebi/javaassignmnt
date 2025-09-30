    import java.util.ArrayList;
    import java.util.Arrays;
    import java.util.Scanner;
    
    public class loops {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); 
        // LOOPS IN JAVA(for, while, do-while)
        int geo = 3;
        do{
            System.out.println("Ayirebi");
            geo++;
        } while(geo < 5);
          
        System.out.println("Loop ended");

        // CONDITIONAL STATEMENTS (if, if-else, if-else-if, switch)
        String name;
        int num;
        boolean isStudent;
      
        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        // Group 1
        if (name.equals("Serwaa")){
            System.out.print("Welcome back Serwaa ");
        }else if (name.isEmpty()){
            System.out.println("You didn't enter your name");
        }else{
            System.out.println("Hello " +  name);
        }

        System.out.print("Enter your age: ");
        num = scanner.nextInt();      

        // Group 2
        if (num >= 18){
            System.out.println("You're an adult ");
        }else if (num == 17){
            System.out.println("You're almost an adult");
        }
        else if (num >= 60){
            System.out.println("Your time has passed");
        }
        else{
            System.out.println("Accessed denied to minors");
        }

        System.out.println("Are you a student? (true/false)");
        isStudent = scanner.nextBoolean();

        //Group 3 
        if(isStudent){
            System.out.println("Welcome student" +  name);
        }else{
            System.out.println("You are not a student");
        }

        // ARRAYS AND ARRAYLISTS IN JAVA
        String [] fruits = {"Apple", "Banana", "Orange", "Mango"};

        for(int a = 0; a < fruits.length; a++){
            System.out.println(fruits[a]);
        }

        String[] cars = {"Volvo", "BMW", "Audi", "Toyota"};

        // ARRAYLIST
        ArrayList<String> carList = new ArrayList<>(Arrays.asList("Volvo", "BMW", "Audi", "Toyota"));

        System.out.println(cars[0]);
        // System.out.println(carList.get(1));

        System.out.println(carList.size());

        carList.add("Mercedes");
        System.out.println(carList.get(4));

        // Modifying array and arraylist elements
        cars[0] = "Ford";
        System.out.println(cars[0]); 

        // Modifying arraylist element
        carList.set(0, "Honda");
        System.out.println(carList.get(0));


        // removing elements from arraylist
        carList.remove("BMW");
        System.out.println(carList.get(1));

        System.out.println(cars[0]);
        System.out.println(carList);



        scanner.close();  
    }
}
