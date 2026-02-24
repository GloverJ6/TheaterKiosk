import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        //Declarations
        int age;

        System.out.println("Welcome to the Theater!");
        System.out.println("What is your age? ");
        age = in.nextInt();

        if (age >= 21)
        {
            System.out.println("You get a paper wrist band!");
        }
    }
}

