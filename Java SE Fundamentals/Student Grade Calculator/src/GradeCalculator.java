import java.sql.SQLOutput;
import java.util.Scanner;

public class GradeCalculator {
    double[] subjectMarks = new double[5];
    double total;
    double average;
    String grade;

    public boolean validMark(double mark){
        if(mark< 0 || mark>100) return false;
        return true;
    }

    Scanner sc = new Scanner(System.in);

    String[] subjects = {
            "Mathematics",
            "English",
            "Malayalam",
            "Science",
            "Social Studies"
    };

    public GradeCalculator(){

        for(int i = 0; i < subjects.length; i++) {
            System.out.println("Enter your marks for " +subjects[i]+" : ");
            double temp = sc.nextDouble();
            boolean valid = validMark(temp);
            while (!valid) {
                System.out.println("Enter a valid mark between 0 and 100");
                temp = sc.nextDouble();
                valid = validMark(temp);

            }
            subjectMarks[i] = temp;

        }

    }

    public double calculateTotal(){
        total = 0;
        for(int i = 0; i < subjectMarks.length; i++) {
            total += subjectMarks[i];

        }
        return total;
    }

    public double calculateAverage(){
        calculateTotal();
        average = total/subjectMarks.length;
        return average;

    }

    public String calculateGrade(double average){
        if(average>=95){
            grade = "A+";
            return "A+";
        }
        if(average>=90){
            grade = "A";
            return "A";
        }
        if(average>=85){
            grade = "B+";
            return "B+";
        }
        if(average>=80){
            grade = "B";
            return "B";
        }
        if(average>=75){
            grade = "C+";
            return "C+";
        }
        if(average>=70){
            grade = "C";
            return "C";
        }
        if(average>=65){
            grade = "D+";
            return "D+";
        }
        if(average>=60){
            grade = "D";
            return "D";
        }
        if(average>30){
            grade = "P";
            return "P";
        }
        grade="F";
        return "F";

    }

    public void passOrFail(){
        calculateAverage();
        calculateGrade(average);
        switch (grade){
            case "A+","A","B+","B","C+","C","D+","D","P" -> System.out.println("Student Passed!");
            case "F" -> System.out.println("Student Failed!");
        }


    }
}
