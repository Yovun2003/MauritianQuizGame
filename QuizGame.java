import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
   //A java quiz game
        /*
        1.Options array[][]--> 2 dimansional
        2. Declare Variables
        3. Welcome message
        4.Question (loop)
        i. options
        ii. Get guess from user
        iii. check our guess
        iv. display final score
         */
   Scanner scanner = new Scanner(System.in);
        String[] questions= {"a) What is the capital city of Mauritius?",
                "b) Which ocean surrounds Mauritius?",
                "c) What was the extinct bird native to Mauritius? ",
                "d) In which year did Mauritius gain independence from Britain? ",
                "e) What is the main language used in everyday communication in Mauritius?"};

        String[][] options={
                {"1. Port Louis","2. Curpipe","3. New york","4.Canada"},
                {"1. Atlantic ocean","2. Indian Ocean","3. Pacific Ocean","4. Artic Ocean"},
                {"1. Kiwi","2. Dodo","3. Parrot","4. Dindon"},
                {"1. 1957","2. 1965","3. 1968","4. 1972"},
                {"1. French","2. English","3. Marathi","4. Mauritian Creole"}};

        int[] answers={1,2,2,3,4};
        int total=0;

        System.out.println("Welcome to Mauritius Knowledge Quiz Game");
        // We do a for loop to provide us all the questions
        for(int i=0;i<questions.length;i++){
            System.out.println(questions[i]);
           // an inner for loop so that when we have the questions, we get the options just below
            for(int j=0;j<options[i].length;j++){
                System.out.println(options[i][j]);
                }
            //This will prompt the user to enter his/her choice
            System.out.println("---------------------");
            System.out.println("Enter your choice: ");
            int choice=scanner.nextInt();
            if (choice == answers[i]) {
                System.out.println("You choosed the right answer.");
                System.out.println("---------------------");
                total++;
            }
            else {
                System.out.println("Wrong answer. Better luck next time.");
                System.out.println("---------------------");
            }
            System.out.println();
            }
        System.out.println("Congratulations, you guessed " + total + " out of " + questions.length + " questions.");
        }


    }

