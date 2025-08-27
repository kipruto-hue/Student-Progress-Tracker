/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */

    public class AddCourseForm extends Form {

    private String courseName;
    private String instructor;

    public AddCourseForm(String courseName, String instructor) {
        super("Add Course Form");
        this.courseName = courseName;
        this.instructor = instructor;
    }

    @Override
    public void submit() {
        System.out.println("New course added: " + courseName + " by " + instructor);
    }
    }

