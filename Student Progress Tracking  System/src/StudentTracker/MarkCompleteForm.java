/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */
public class MarkCompleteForm {
    
    // Abstract class (Abstraction)
    abstract class Form {
        private String formTitle;
    
    public Form(String formTitle ){
        this.formTitle =formTitle;
    }
    
    public String getFormTitle(){
        return formTitle;
    }
   
    //Abstract methid - must be implemented by child classes
     public abstract void submit();
     
     //Inheritance +Polymorphism
     public class MarkCompleteForm extends Form {
         
         private String courseName;
         
         public MarkCompleteForm(String courseName) {
             super ("Mark Course Complete Form");
             this. courseName =courseName;
         }
       
         @Override
         public void submit(){
             System.out.println("Course'"+courseName+"'marked as complete");
         }
     }
    
      
    

