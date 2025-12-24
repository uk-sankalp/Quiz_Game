import manager.QuizManager;
import models.Question;

public class Main {
    public static void main(String[] args) {
        QuizManager qm=new QuizManager();
        qm.addQuestion(new Question("What the oficial Language of karnataka", "English","Telagu","Kannada","Tamil",'C'));
        qm.addQuestion(new Question("What the National Animal Of India", "Dog","Tiger","Lion","Dear",'B'));
        qm.addQuestion(new Question("What is the size of int in java , in Bytes", "1","2","4","8",'C'));
        qm.startQuiz();
    }
}
