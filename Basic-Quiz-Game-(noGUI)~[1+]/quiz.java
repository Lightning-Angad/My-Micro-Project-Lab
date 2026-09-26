import java.util.Scanner;

public class quiz {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] questions = {"Q1) What is the full form of UPS?", 
                              "Q2) Which data structure follows First In First Out (FIFO) concept?", 
                              "Q3) Which of the following is a self-replicating malware?", 
                              "Q4) Who is the father of the modern computer science?", 
                              "Q5) The IP Address 180.45.100.01 belongs to which class?"};

        String[][] options = {{"1. Uninterrupted Power Supply.", "2. Universal Power Supply.", "3. Unique Processing System.", "4. Uninterrupted Power System."}, 
                             {"1. Stack.", "2. Queue.", "3. Tree.", "4. Graph."}, 
                             {"1. Botnet.", "2. Rootkit.", "3. Worm", "4. Ransomware."}, 
                             {"1. Jane Eyre.", "2. Sam Altman.", "3. Albert Einstein.", "4. Alan Turing."}, 
                             {"1. Class A.", "2. Class B.", "3. Class C.", "4. Class D."}};
        
        int[] answers = {1, 2, 3, 4, 2};
        int score=0;

        System.out.println ("----------      Welcome to Quize        ----------");

        for (int i=0; i<questions.length; i++) {
            System.out.println (questions[i]);
            for (String O: options[i]){
                System.out.println (O);
            }
            System.out.print ("Enter Your Choice: ");
            int checker = sc.nextInt();

            if (checker == answers[i]) {
                System.out.println ("\nCORRECT !!\n");
                score++;
            } else {
                System.out.println ("\nWRONG !!\n");
            }
        }

        System.out.printf ("FINAL SCORE: %d\n", score);

        sc.close();
    }
}