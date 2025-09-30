public class Practice1 {
    public static void main(String[] args) {
        int age = 20;
        double height = 5.7;
        char grade = 'B';
        boolean isWorking = true;

        // String concatenation
        String message = "I am the best" + " Yes me Serwaa";
        String s = "I love cats";
        String messy = "I love cats and dogs";

        // arrays & index position
        String[] fruits = {"apple", "mango", "orange"};
        fruits[1] = "banana";

        // looping through an array
        for (int a = 0; a < fruits.length; a++)
{
    System.out.println("Fruits" + a + ":" + fruits[a]);
}       
    
        System.out.println(message.length());
        System.out.println("my height:" + height);
        System.out.println("my grade:" + grade);
        System.out.println("is working:" + isWorking);
        System.out.println(age);
        // String methods   replace, trim, indexOf, substring
        System.out.println(s.replace("cats", "dogs"));
        System.out.println(messy.trim());
        System.out.println(fruits[1]);
        // System.out.println(Arrays.toString(numbers));
    }
}
