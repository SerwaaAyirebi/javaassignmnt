import java.util.Scanner;

public class methods {
    public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);

        String name = "Serwaa Ayirebi";
        int age = 23;

        happyBirthday(name, age);

        System.out.println("Enter your name:");
        String you = scanner.nextLine();

        if(paternityCheck(you)){
            System.out.println("You're the father");
        }else{
            System.out.println("Sorry! You're not the father");
        }

        scanner.close();

    }
    
    static void happyBirthday (String sweetgal, int age) {
        System.out.println("Happy Birthday to you");
        System.out.println("Happy Birthday to you dear, you are " + age + "years old");
        System.out.println("You are the best " + sweetgal);
        System.out.println("Happy Birthday to you");
    }
    static boolean paternityCheck(String you){
        if (you.equals("Daniel")){
            return true;
        }else {
            return false;
        }
    }
   
}
