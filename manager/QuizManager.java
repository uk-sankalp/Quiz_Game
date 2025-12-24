package manager;
import java.util.*;
import models.Question;
public class QuizManager {
    List<Question> ques=new ArrayList<>();
    public void addQuestion(Question q){
        ques.add(q);
    }
    public void startQuiz(){
        Scanner sc=new Scanner(System.in);
        int score=0;
        for(Question q:ques){
            System.out.println(q.getQuestion());
            System.out.println("A :"+q.getOptionA());
            System.out.println("B :"+q.getOptionB());
            System.out.println("C :"+q.getOptionC());
            System.out.println("D :"+q.getOptionD());
            System.out.println("Enter Your Answer :");
            char userAns=Character.toUpperCase(sc.next().charAt(0));
            if(userAns==q.getAnswer()){
                score++;
                System.out.println("Correct!");
            }
            else{
                System.out.println("Wrong Answer!. The Correct Option Is "+q.getAnswer());
            }
        }
        System.out.println("Quiz Compleated....");
        System.out.println("Your Score : "+score+"/"+ques.size());
        sc.close();
    }
}
