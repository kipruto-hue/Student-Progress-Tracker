/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */

    public class TestPolymorphism {
    public static void main(String[] args) {
        
// Person class demo (Encapsulation)
        Person student = new Person("Alice", "alice@mail.com");
        student.displayInfo();
       
        // Polymorphism: same method 'submit()' behaves differently
        Form form1 = new MarkCompleteForm("Java Programming");
        Form form2 = new TrackProcessForm("PROC12345");
        Form form3 = new AddCourseForm("Data Structures", "Dr. Smith");
        
        // Each form uses its own version of submit()
        form1.submit();
        form2.submit();
        form3.submit();
    }
}
