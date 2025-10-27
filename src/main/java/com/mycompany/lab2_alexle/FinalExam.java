/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2_alexle;

/**
 *
 * @author tanal
 */
public class FinalExam extends GradedActivity {
    private int numQuestions;
    private double pointsEach;
    private int numMissed;
    
    public FinalExam(int numQuestions, int numMissed) {
        this.numQuestions = numQuestions;
        this.numMissed = numMissed;
        
        pointsEach = 100.0 / numQuestions;
        double numericScore = 100.0 - (numMissed * pointsEach);
        
        setScore(numericScore);
    }
    
    
    public double getPointsEach() {
        return pointsEach;
    }
    
    public int getNumMissed() {
       return numMissed;
    }

    public int getNumQuestions() {
        return numQuestions;
    }

    public void setNumQuestions(int numQuestions) {
        this.numQuestions = numQuestions;
    }

    public void setPointsEach(double pointsEach) {
        this.pointsEach = pointsEach;
    }

    public void setNumMissed(int numMissed) {
        this.numMissed = numMissed;
    }    
}
