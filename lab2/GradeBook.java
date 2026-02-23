public class GradeBook {
    
    String studentName;
    int assignmentScore; 
    int examScore;       
    double finalGrade;

    public GradeBook(String name, int aScore, int eScore) {
        studentName = name;
        assignmentScore = aScore;
        examScore = eScore;
    }

    public void calculateResult() {
        finalGrade = ((double) assignmentScore * 0.40) + ((double) examScore * 0.60);
    }

    public void displaySummary() {
        System.out.println("Name: [" + studentName + "]\n" +
                           "Raw Scores: [" + assignmentScore + "] | [" + examScore + "]\n" +
                           "Final Weighted Grade: [" + finalGrade + "]%");
    }

    public static void main(String[] args) {
        GradeBook student = new GradeBook("Alex", 85, 92);
        student.calculateResult();
        student.displaySummary();
    }
}