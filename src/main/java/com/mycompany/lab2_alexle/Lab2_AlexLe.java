/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab2_alexle;

/**
 *
 * @author tanal
 */
public class Lab2_AlexLe {

    public static void main(String[] args) {
        FinalExam exam = new FinalExam(100, 46);
        
        System.out.println("How many questions are there on the exam? " + exam.getNumQuestions());
        System.out.println("How many questions did the student miss? " + exam.getNumMissed());
        System.out.println("Each question counts for " + exam.getPointsEach());
        System.out.println("The exam score is " + exam.getScore());
        System.out.println("The exam grade is " + exam.getGrade());
    
        CourseGrades myGrades = new CourseGrades();

        GradedActivity lab = new GradedActivity();
        lab.setScore(85);
        PassFailExam passFail = new PassFailExam(10, 2, 5); 

        Essay essay = new Essay();
        essay.setScore(20, 17, 10, 23);
        FinalExam finalExam = new FinalExam(50, 5); 
        myGrades.setLab(lab);
        myGrades.setPassFailExam(passFail);
        myGrades.setEssay(essay);
        myGrades.setFinalExam(finalExam);

        System.out.println(myGrades.toString());
    
    }
}
