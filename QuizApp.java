import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("=== QUIZ APPLICATION ===");
        System.out.println("Answer the following question");

        System.out.println("\n1. Who is known as the Father of Java?");
        System.out.println("a) Dennis Ritchie");
        System.out.println("b) James Gosling");
        System.out.println("c) Bjarne Stroustrup");
        System.out.println("d) Guido van Rossum");

        char ans1 = sc.next().charAt(0);

        if(ans1 == 'b') {
            score++;
        }

        System.out.println("\n2. Which company developed Java?");
        System.out.println("a) Microsoft");
        System.out.println("b) Apple");
        System.out.println("c) Sun Microsystems");
        System.out.println("d) IBM");

        char ans2 = sc.next().charAt(0);

        if(ans2 == 'c') {
            score++;
        }
        
        System.out.println("\n3. Which keyword is used to create a class in Java?");
        System.out.println("a) class");
        System.out.println("b) object");
        System.out.println("c) define");
        System.out.println("d) create");

        char ans3 = sc.next().charAt(0);

        if(ans3 == 'a') {
            score++;
        }

        System.out.println("\n4. Which method is the entry point of a Java program?");
        System.out.println("a) start()");
        System.out.println("b) run()");
        System.out.println("c) main()");
        System.out.println("d) execute()");

        char ans4 = sc.next().charAt(0);

        if(ans4 == 'c') {
            score++;
        }

        System.out.println("\n5. Java is a ______ language.");
        System.out.println("a) Procedural");
        System.out.println("b) Object-Oriented");
        System.out.println("c) Assembly");
        System.out.println("d) Machine");

        char ans5 = sc.next().charAt(0);

        if(ans5 == 'b') {
            score++;
        }

        System.out.println("\n6. Which symbol is used to end a statement in Java?");
        System.out.println("a) : ");
        System.out.println("b) , ");
        System.out.println("c) . ");
        System.out.println("d) ; ");

        char ans6 = sc.next().charAt(0);

        if(ans6 == 'd') {
            score++;
        }

        System.out.println("\n7. Which package contains Scanner class?");
        System.out.println("a) java.io");
        System.out.println("b) java.net");
        System.out.println("c) java.uti");
        System.out.println("d) java.lang");

        char ans7 = sc.next().charAt(0);

        if(ans7 == 'c') {
            score++;
        }

        System.out.println("\n8. Which keyword is used for inheritance?");
        System.out.println("a) inherit");
        System.out.println("b) extends");
        System.out.println("c) implements");
        System.out.println("d) super");

        char ans8 = sc.next().charAt(0);

        if(ans8 == 'b') {
            score++;
        }

        System.out.println("\n9. Which data type stores whole numbers?");
        System.out.println("a) float");
        System.out.println("b) char");
        System.out.println("c) int");
        System.out.println("d) boolean");

        char ans9 = sc.next().charAt(0);

        if(ans9 == 'c') {
            score++;
        }

        System.out.println("\n10. Which loop is guaranteed to execute at least once?");
        System.out.println("a) for");
        System.out.println("b) while");
        System.out.println("c) do-while");
        System.out.println("d) foreach");

        char ans10 = sc.next().charAt(0);

        if(ans10 == 'c') {
            score++;
        }

        System.out.println("\n=== RESULT ===");
        System.out.println("Your Score: " + score + "/10");

        if(score >= 8) {
            System.out.println("Excellent!");
        }
        else if(score >= 5) {
            System.out.println("Good Job!");
        }
         else {
            System.out.println("Keep Practicing!");
        }

        sc.close();

    }
}