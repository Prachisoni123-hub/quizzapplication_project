package com.prachisoni.quizapp;
import java.util.*;
import java.util.Map;
import java.util.Scanner;
public class Main{

public static void main(String args[]){
    Quiz q = new Quiz();
    q.logic();

}}
// A,B,C,D
class Quiz{
    Scanner sc = new Scanner(System.in);
    int correctAnsCount =0;
    int wrongAnsCount =0 ;
    public void logic(){

        Questions q1 = new Questions( " which statement is true about java ?" , " Java is a sequence-dependent programming language", " Java is a code dependent programming language", " Java is a platform-dependent programming language" ,  "Java is a platform-independent programming language");

        Questions q2 = new Questions( " What is the extension of java code files?", ".js", ".txt", ".class",".java");
        Questions q3 = new Questions( "Who invented Java Programming?"," Guido van Rossum", "James Gosling","Dennis Ritchie","Bjarne Stroustrup");

        Questions q4 = new Questions( "what is the behaviour od strings in java", "mutable", "immutable","both","none of these");
     Map<Questions,Character> hmap=new HashMap<>();
        hmap.put(q1,'D');
        hmap.put(q2,'D');
        hmap.put(q3 ,'B');
        hmap.put(q4 ,'B');
        for (Map.Entry<Questions, Character> map : hmap.entrySet()) {
            Questions currentQuestion = map.getKey();  // Access the Questions object
            char correctAnswer = map.getValue();       // Access the correct answer (A, B, C, D)

            // Print the question and options
            System.out.println(currentQuestion.getQuestion());
            System.out.println("A. " + currentQuestion.getOption1());
            System.out.println("B. " + currentQuestion.getOption2());
            System.out.println("C. " + currentQuestion.getOption3());
            System.out.println("D. " + currentQuestion.getOption4());
            System.out.println("Enter Your Answer");
            Character ans = sc.next().charAt(0);

             int cans =Character.compare(ans,map.getValue());
             if(cans==0){
                 System.out.println("correct");
                 correctAnsCount++;
             } else{
                 System.out.println("wrong");
                 wrongAnsCount++;
             }
        }
System.out.println();
        System.out.println(" ---------- Result--------");
        System.out.println("TOTAL QUESTIONS :" + hmap.size()); // total no of questions
    System.out.println("wrong Answer Questions :" +wrongAnsCount);
    System.out.println("correct AnswerQuestions: " + correctAnsCount);
    int percentage = ((100 *correctAnsCount)/hmap.size());
    System.out.println("Percentage : " +percentage);
if(percentage > 95){
    System.out.println(" performance : bery good");
} else if(percentage <35){
    System.out.println("performance : very low");
}else{
    System.out.println("performance : Medium");
}
    }
}
