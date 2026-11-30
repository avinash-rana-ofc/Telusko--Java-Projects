
public class QuestionService {
   Question[] questions = new Question[5];

     public void playQuiz(){
        questions[0] = new Question("Which language is primarily used to develop Android apps?", "Python", "Java  ", "HTML", "SQL", "Java");
        questions[1] = new Question("Which of these is not a primitive data type in Java?", "int", "char", "boolean", "String", "String");
        questions[2] = new Question("Which data type is used to store a whole number in Java?", "float", "String  ", "int", "char", "int");
        questions[3] = new Question("What does JVM stand for?", "Java Variable Machine", "Java Virtual Machine ", "Java Visual Method", "Java Verified Machine", "Java Virtual Machine");
        questions[4] = new Question("Which keyword is used to inherit a class in Java?", "implements", "extends  ", "inherits", "super", "extends");

        System.out.print(questions);
     }
}
