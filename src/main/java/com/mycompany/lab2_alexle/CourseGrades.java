    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package com.mycompany.lab2_alexle;

    /**
     *
     * @author tanal
     */
    public class CourseGrades implements Analyzable {
        private GradedActivity[] grades;
        private int NUM_GRADES = 4;

        public CourseGrades() {
            grades = new GradedActivity[NUM_GRADES];
        }

        public void setLab(GradedActivity aLab) {
            grades[0] = aLab;
        }

        public void setPassFailExam(PassFailExam aPassFailExam) {
            grades[1] = aPassFailExam;
        }

        public void setEssay(Essay anEssay) {
            grades[2] = anEssay;
        }

        public void setFinalExam(FinalExam aFinalExam) {
            grades[3] = aFinalExam;
        }

        @Override
        public String toString() {
            String str = String.format("%-20s %-5.1f %s: %s\n"
                    + "%-20s %-5.1f %s: %s\n"
                    + "%-20s %-5.1f %s: %s\n"
                    + "%-20s %-5.1f %s: %s\n"
                    + "Average Score: %.1f\n"
                    + "Highest Score: %.1f\n"
                    + "Lowest Score: %.1f",
                    "Lab Score: ",grades[0].getScore(), "Grade: ",grades[0].getGrade(),
                    "Pass/Fail Exam Score: ", grades[1].getScore(), "Grade: ",grades[1].getGrade(),
                    "Essay Score:", grades[2].getScore(), "Grade: ",grades[2].getGrade(),
                    "Final Exam Score: ", grades[3].getScore(), "Grade: ", grades[3].getGrade(), 
                    this.getAverage(), this.getHighest().getScore(),  
                    this.getLowest().getScore());

            return str;
        }

    /**
     * gets average of all scores
     * @return average of all score
     */
    @Override
    public double getAverage() {
        double avg = 0;
        for (int i = 0; i < grades.length; i++) {
            avg += grades[i].getScore();
        }
        
        double result = avg / (grades.length);
        return result;
    }

    /**
     * gets the highest score of the array
     * @return the highest value score of the array
     */
    @Override
    public GradedActivity getHighest() {
        if (grades.length == 0) {
            return null;
        }
        
        double highest = 0;
        for (int i = 0; i < grades.length; i++) {
            if (highest < grades[i].getScore()) {
                highest = grades[i].getScore();
            }
        }
        
        GradedActivity top = new GradedActivity();
        top.setScore(highest);
        return top;
    }

    /**
     * gets the lowest score of the array
     * @return the lowest value score of the array
     */
    @Override
    public GradedActivity getLowest() {
        if (grades.length == 0) {
            return null;
        }
        
        double lowest = 100;
        for (int i = 0; i < grades.length; i++) {
            if (lowest > grades[i].getScore()) {
                lowest = grades[i].getScore();
            }
        }
        
        GradedActivity bottom = new GradedActivity();
        bottom.setScore(lowest);
        return bottom;
    }
}
