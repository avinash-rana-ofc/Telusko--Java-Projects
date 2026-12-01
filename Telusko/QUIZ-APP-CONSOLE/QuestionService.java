import java.util.Scanner;

public class QuestionService {
   Question[] questions = new Question[5];
   String[] selection = new String[5];

   public QuestionService() {
      questions[0] = new Question(1, "Which language is primarily used to develop Android apps?", "Python", "Java  ",
            "HTML", "SQL", "Java");
      questions[1] = new Question(2, "Which of these is not a primitive data type in Java?", "int", "char", "boolean",
            "String", "String");
      questions[2] = new Question(3, "Which data type is used to store a whole number in Java?", "float", "String  ",
            "int", "char", "int");
      questions[3] = new Question(4, "What does JVM stand for?", "Java Variable Machine", "Java Virtual Machine ",
            "Java Visual Method", "Java Verified Machine", "Java Virtual Machine");
      questions[4] = new Question(5, "Which keyword is used to inherit a class in Java?", "implements", "extends  ",
            "inherits", "super", "extends");
   }

   public void playQuiz() {
      int i = 0;
      for (Question question : questions) {
         System.out.println(question.getQuestion());
         System.out.println(question.getOption1());
         System.out.println(question.getOption2());
         System.out.println(question.getOption3());
         System.out.println(question.getOption4());
         Scanner sc = new Scanner(System.in);
         System.out.println("Select your answer.");
         selection[i] = sc.nextLine();
         i++;
         // sc.close();
      }

      int idx = 0;
      for (String s : selection) {
         System.out.println("The answers you selected for id: " + questions[idx].getId());
         System.out.println(s);
         idx++;
      }
   }

   public void printScore() {
      int score = 0;
      for (int i = 0; i < questions.length; i++) {
         Question que = questions[i];
         String answer = que.getAnswer();
         String userAnswer = selection[i];
         if (userAnswer.equals(answer)) {
            score++;
         }else{
            System.out.println("Answer for question id " + que.getId() + " is: " + answer);
         }
      }

      System.out.println("Your final score is: " + score);
   }
}
