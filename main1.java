import java.util.Arrays;

public class main1 {
    public static void main(String[] args) {
        int age = 20;
        age = 45;
        System.out.println(age);

        System.out.println("Hi,\nMy name is Serwaa");
        System.out.println("I am the best" + " Yes me Serwaa");
        System.out.println("dans\toman");
        System.out.println("i said \"excuse me\"");
        System.out.println("abc\b");

        int[] numbers = {3, 5,6 , 7, 1};
        Arrays.sort(numbers);
        System.out.println("Sorted numbers" + Arrays.toString(numbers));

        int [][] matrix = new int [2][2];
        matrix[1][1] = 1;
        System.out.println(Arrays.deepToString(matrix));
    }

    
}   