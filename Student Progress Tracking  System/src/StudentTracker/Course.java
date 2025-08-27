/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */
public class Course {

    private String title;
    private String platform;
    private int completionMarks;

    public Course(String title, String platform, int completionMarks) {
        this.title = title;
        this.platform = platform;
        this.completionMarks = completionMarks;
    }

    public void markComplete(int studentId) {
        // Update DB to mark module as complete
    }

    public void reviewCourse() {
        // Logic to print course review
    }
}
    

