/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2_alexle;

/**
 *
 * @author tanal
 */
public class PassFailActivity extends GradedActivity {
    private double minPassingScore;
    
    public PassFailActivity(double minPassingScore) {
        this.minPassingScore = minPassingScore;
    }

    /**
     * gives final grade
     * @return a char of the final grade
     */
    @Override
    public char getGrade() {
        if (super.getScore() < minPassingScore) {
            return 'F';
        }
        return 'P';
    }
}
